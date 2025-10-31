package ar.edu.utn.frba.dds.servicioagregador.services.impl;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Administrador;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Archivo;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteDinamica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteEstatica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteDinamicaAdapter;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteEstaticaAdapter;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteProxyAdapter;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.TipoFuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.solicitudes.EstadoSolicitud;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.solicitudes.MotivoSolicitud;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.solicitudes.PosibleEstado;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.solicitudes.SolicitudEliminacion;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.AdministradorDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ContribuyenteDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.FuenteDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.EstadoSolicitudInputDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.SolicitudEliminacionInputDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.EstadoSolicitudOutputDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.SolicitudEliminacionOutputDto;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.ISolicitudRepository;
import ar.edu.utn.frba.dds.servicioagregador.services.ISolicitudService;
import ar.edu.utn.frba.dds.servicioagregador.services.fuenteFactory.FuenteFactory;
import ar.edu.utn.frba.dds.servicioagregador.services.spam.DetectorDeSpam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SolicitudService implements ISolicitudService {
  private final ISolicitudRepository solicitudRepository;
  private final IHechoRepository hechoRepository;
  private final DetectorDeSpam detectorDeSpam;

  @Autowired
  private FuenteFactory fuenteFactory;

  public SolicitudService(ISolicitudRepository solicitudRepository, IHechoRepository hechoRepository, DetectorDeSpam detectorDeSpam) {
    this.solicitudRepository = solicitudRepository;
    this.hechoRepository = hechoRepository;
    this.detectorDeSpam = detectorDeSpam;
  }

  @Override
  public SolicitudEliminacionOutputDto crearSolicitud(SolicitudEliminacionInputDto solicitud) {
    SolicitudEliminacion solicitudEliminacion = new SolicitudEliminacion(
        Contribuyente.builder()
            .nombre(solicitud.getContribuyente().getNombre())
            .apellido(solicitud.getContribuyente().getApellido())
            .fechaNacimiento(solicitud.getContribuyente().getFechaDeNacimiento())
            .build(),
        this.hechoRepository.findHechoById(solicitud.getHechoId()),
        new MotivoSolicitud(solicitud.getMotivo()));

    if (this.detectorDeSpam.esSpam(solicitud.getMotivo())) {
      solicitudEliminacion.rechazarPorSpam();
    }

    solicitudEliminacion.agregarEstadoPendiente();

    this.solicitudRepository.save(solicitudEliminacion);
    return this.solicitudToDto(solicitudEliminacion);
  }

  @Override
  public List<SolicitudEliminacionOutputDto> obtenerSolicitudes() {
    List<SolicitudEliminacion> solicitudes = this.solicitudRepository.findAll();
    return solicitudes.stream().map(this::solicitudToDto).collect(Collectors.toList());
  }

  @Override
  public EstadoSolicitudOutputDto cambiarEstadoSolicitud(String solicitudId, EstadoSolicitudInputDto estadoSolicitudDto) {
    SolicitudEliminacion solicitudEliminacion = this.solicitudRepository.findSolicitudById(solicitudId);
    Hecho hechoEliminado = solicitudEliminacion.getHechoAEliminar();
    var administrador = estadoSolicitudDto.getAdministrador();

    if (estadoSolicitudDto.getEstado().equals("CONFIRMADA")) {
      solicitudEliminacion.aceptarSolicitud(new Administrador(administrador.getNombre(), administrador.getApellido())); //TODO CAMBIAR A ID
      this.configurarAdapter(hechoEliminado.getFuente());
      hechoEliminado.getFuente().eliminarHecho(hechoEliminado);
    } else if (estadoSolicitudDto.getEstado().equals("RECHAZADA")) {
      solicitudEliminacion.rechazarSolicitud(new Administrador(administrador.getNombre(), administrador.getApellido()));
    } else {
      throw new IllegalArgumentException("El estado no es valido");
    }

    this.hechoRepository.save(solicitudEliminacion.getHechoAEliminar());
    this.solicitudRepository.save(solicitudEliminacion);
    return this.estadoToDto(solicitudEliminacion.getUltimoEstadoSolicitud());
  }

  @Override
  public SolicitudEliminacionOutputDto conseguirSolicitud(String id) {
    return this.solicitudToDto(this.solicitudRepository.findSolicitudById(id));
  }

  @Override
  public List<EstadoSolicitudOutputDto> obtenerEstadosDeSolicitudId(String id) {



    return this.solicitudRepository.findSolicitudById(id)
        .getEstadosDeSolicitud()
        .stream()
        .map(this::estadoToDto)
        .collect(Collectors.toList());
  }

  public List<SolicitudEliminacionOutputDto> obtenerSolicitudesPendientes() {
    return this.solicitudRepository.findAll()
        .stream()
        .filter(s -> PosibleEstado.PENDIENTE.equals(s.getEstadoSolicitudActual()))
        .map(this::solicitudToDto)
        .collect(Collectors.toList());
  }


  // -> TO DTOS
  private SolicitudEliminacionOutputDto solicitudToDto(SolicitudEliminacion solicitud) {
    SolicitudEliminacionOutputDto outputDto = new SolicitudEliminacionOutputDto();
    outputDto.setId(solicitud.getId());
    outputDto.setHechoId(solicitud.getHechoAEliminar().getId());
    outputDto.setHechoTitulo(solicitud.getHechoAEliminar().getTitulo());
    outputDto.setContribuyente(new ContribuyenteDto().builder() //TODO ver el new aca tmb
        .nombre(solicitud.getSolicitante().getNombre())
        .apellido(solicitud.getSolicitante().getApellido())
        .fechaDeNacimiento(solicitud.getSolicitante().getFechaNacimiento())
        .build());
    outputDto.setMotivo(solicitud.getMotivoSolicitud().getDescripcion());
    outputDto.setFechaAlta(solicitud.getFechaSolicitud());
    return outputDto;
  }

  private EstadoSolicitudOutputDto estadoToDto(EstadoSolicitud estadoSolicitud) {
    EstadoSolicitudOutputDto outputDto = new EstadoSolicitudOutputDto();

    if (outputDto.getAdministrador() != null) {
      outputDto.setAdministrador(new AdministradorDto(estadoSolicitud.getAdministrador().getNombre(), estadoSolicitud.getAdministrador().getApellido()));

    }

    if (outputDto.getFechaDeRevision() != null) {
      outputDto.setFechaDeRevision(estadoSolicitud.getFechaDeRevision());
    }

    outputDto.setEstado(estadoSolicitud.getPosibleEstado().name());
    return outputDto;
  }

  private void configurarAdapter(Fuente fuente) {

    switch (fuente.getTipo()) {
      case "estatica":
        this.fuenteFactory.setearFuenteEstaticaAdapter((FuenteEstatica) fuente);
        break;
      case "dinamica":
        this.fuenteFactory.setearFuenteDinamicaAdapter((FuenteDinamica) fuente);
        break;
      case "proxy":
        this.fuenteFactory.setearFuenteProxyAdapter((FuenteProxy) fuente);
        break;
      default:
        throw new IllegalArgumentException("El tipo de fuente no es valido");
    }
  }
}