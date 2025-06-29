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
  private FuenteEstaticaAdapter fuenteEstaticaAdapter;
  @Autowired
  private FuenteDinamicaAdapter fuenteDinamicaAdapter;
  @Autowired
  private FuenteProxyAdapter fuenteProxyAdapter;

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
        this.hechoRepository.findById(solicitud.getHechoId()),
        new MotivoSolicitud(solicitud.getMotivo()));

    if (this.detectorDeSpam.esSpam(solicitud.getMotivo())) {
      solicitudEliminacion.rechazarPorSpam();
    }

    this.solicitudRepository.save(solicitudEliminacion);
    return this.solicitudToDto(solicitudEliminacion);
  }

  @Override
  public EstadoSolicitudOutputDto cambiarEstadoSolicitud(String solicitudId, EstadoSolicitudInputDto estadoSolicitudDto) {
    SolicitudEliminacion solicitudEliminacion = this.solicitudRepository.findById(solicitudId);
    Hecho hechoEliminado = solicitudEliminacion.getHechoAEliminar();
    var administrador = estadoSolicitudDto.getAdministrador();

    if (estadoSolicitudDto.getEstado().equals("CONFIRMADA")) {
      solicitudEliminacion.aceptarSolicitud(new Administrador(administrador.getNombre(), administrador.getApellido()));
      this.mapTipoFuente(hechoEliminado.getTipoFuente()).eliminarHecho(hechoEliminado); // elimina en la fuente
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
    return this.solicitudToDto(this.solicitudRepository.findById(id));
  }

  @Override
  public List<EstadoSolicitudOutputDto> obtenerEstadosDeSolicitudId(String id) {

    return this.solicitudRepository.findEstadosByIdSolicitud(id)
        .stream()
        .map(this::estadoToDto)
        .collect(Collectors.toList());
  }


  // -> TO DTOS
  private SolicitudEliminacionOutputDto solicitudToDto(SolicitudEliminacion solicitud) {
    SolicitudEliminacionOutputDto outputDto = new SolicitudEliminacionOutputDto();
    outputDto.setId(solicitud.getId());
    outputDto.setHechoId(solicitud.getHechoAEliminar().getId());
    outputDto.setContribuyente(new ContribuyenteDto().builder()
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
    outputDto.setAdministrador(new AdministradorDto(estadoSolicitud.getAdministrador().getNombre(), estadoSolicitud.getAdministrador().getApellido()));
    outputDto.setFechaDeRevision(estadoSolicitud.getFechaDeRevision());
    outputDto.setEstado(estadoSolicitud.getPosibleEstado().name());
    return outputDto;
  }


  // mappeos
  private Fuente mapTipoFuente(TipoFuente tipo) {
    switch (tipo) {
      case ESTATICA:
        return new FuenteEstatica(fuenteEstaticaAdapter);
      case DINAMICA:
        return new FuenteDinamica(fuenteDinamicaAdapter);
      case PROXY:
        return new FuenteProxy(fuenteProxyAdapter);
      default:
        throw new IllegalArgumentException("Tipo de fuente invalido");
    }
  }
}