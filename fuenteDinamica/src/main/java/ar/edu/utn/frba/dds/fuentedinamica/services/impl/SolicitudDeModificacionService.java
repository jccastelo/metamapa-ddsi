package ar.edu.utn.frba.dds.fuentedinamica.services.impl;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Administrador;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Categoria;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Etiqueta;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.contenidoMultimedia.ContenidoMultimedia;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.contenidoMultimedia.TipoContenido;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.exceptions.SolicitudNoEncontradaException;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.EstadoRevision;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.HechoSnapshot;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.PosibleEstado;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.SolicitudDeModificacion;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.ubicacion.Ubicacion;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.AdministradorDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContribuyenteDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.EstadoRevisionDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input.SolicitudDeModificacionInputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.SolicitudDeModificacionOutputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IAdministradorRepository;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IContribuyenteRepository;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.ISolicitudDeModificacionRepository;
import ar.edu.utn.frba.dds.fuentedinamica.services.ISolicitudDeModificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class SolicitudDeModificacionService implements ISolicitudDeModificacionService {

  @Autowired
  private ISolicitudDeModificacionRepository solicitudRepository;

  @Autowired
  private IHechoRepository hechoRepository;

  @Autowired
  private ApiWebService apiWebService;

  @Autowired
  private IContribuyenteRepository contribuyenteRepository;

  @Override
  public SolicitudDeModificacionOutputDTO crearSolicitud(SolicitudDeModificacionInputDTO solicitudDto) {

    Contribuyente solicitante = this.contribuyenteFromDto(solicitudDto.getSolicitante());

    var hechoOpt = this.hechoRepository.findById(solicitudDto.getIdHecho());

    Hecho hechoARevisar = hechoOpt.orElseThrow(() ->
        new RuntimeException("Hecho no encontrado con id: " + solicitudDto.getIdHecho()));

    HechoSnapshot hechoModificado = this.hechoSnapFromDto(solicitudDto.getHechoModificado());

    SolicitudDeModificacion solicitud = new SolicitudDeModificacion(solicitante, hechoARevisar, hechoModificado);
    this.solicitudRepository.save(solicitud);
    return solicitudDeModificacionOutputDTO(solicitud);
  }

  @Override
  public List<SolicitudDeModificacionOutputDTO> obtenerSolicitudes(){
    return this.solicitudRepository
        .findAll()
        .stream()
        .map(this::solicitudDeModificacionOutputDTO)
        .toList();
  }

  @Override
  public SolicitudDeModificacionOutputDTO buscarPorId(String id) {
    var solicitudOpt = this.solicitudRepository.findById(id);

    SolicitudDeModificacion solicitud = solicitudOpt.orElseThrow(() ->
        new RuntimeException("Solicitud no encontrada con id: " + id));
    return this.solicitudDeModificacionOutputDTO(solicitud);
  }

  public List<EstadoRevisionDto> obtenerEstadosRevision(String idSolicitud) {
    var solicitudOpt = this.solicitudRepository.findById(idSolicitud);

    SolicitudDeModificacion solicitud = solicitudOpt.orElseThrow(() ->
        new RuntimeException("Solicitud no encontrada con id: " + idSolicitud));

    return this.estadosToDto(solicitud.getEstadosRevision());
  }


  @Override
  public List<SolicitudDeModificacionOutputDTO> filtrarPorEstado(PosibleEstado estado) {
    return solicitudRepository
        .findByUltimoEstado(estado)
        .stream()
        .map(this::solicitudDeModificacionOutputDTO)
        .collect(Collectors.toList());
  }

  @Override
  public void aceptarSolicitud(String id, Administrador administrador) {
    var solicitudOpt = this.solicitudRepository.findById(id);

    SolicitudDeModificacion solicitud = solicitudOpt.orElseThrow(() ->
        new RuntimeException("Solicitud no encontrada con id: " + id));

    if (solicitud == null) {
      throw new SolicitudNoEncontradaException();
    }
    solicitud.aceptarRevision(LocalDateTime.now(), administrador);
    this.solicitudRepository.save(solicitud);
    Hecho hecho = solicitud.getHechoARevisar();
    this.hechoRepository.save(hecho);
    this.apiWebService.editarHechoEnAgregador(this.hechoToDto(hecho));
  }

  @Override
  public void aceptarConSugerencia(String id, Administrador administrador, String comentario) {
    var solicitudOpt = this.solicitudRepository.findById(id);

    SolicitudDeModificacion solicitud = solicitudOpt.orElseThrow(() ->
        new RuntimeException("Solicitud no encontrada con id: " + id));

    if (solicitud == null) {
      throw new SolicitudNoEncontradaException();
    }
    solicitud.aceptarConSugerencia(LocalDateTime.now(), administrador, comentario);
    solicitudRepository.save(solicitud);
    Hecho hecho = solicitud.getHechoARevisar();
    this.hechoRepository.save(hecho);
    this.apiWebService.editarHechoEnAgregador(this.hechoToDto(hecho));
  }

  @Override
  public void rechazarSolicitud(String id, Administrador administrador) {
    var solicitudOpt = this.solicitudRepository.findById(id);

    SolicitudDeModificacion solicitud = solicitudOpt.orElseThrow(() ->
        new RuntimeException("Solicitud no encontrada con id: " + id));

    if (solicitud == null) {
      throw new SolicitudNoEncontradaException();
    }
    solicitud.rechazarRevision(LocalDateTime.now(), administrador);
    solicitudRepository.save(solicitud);
  }

  @Override
  public List<HechoOutputDTO> obtenerHechos() {
    return this.solicitudRepository.findAll()
        .stream()
        .filter(s -> PosibleEstado.PENDIENTE.equals(s.getEstadoRevisionActual()))
        .map(SolicitudDeModificacion::getHechoARevisar)
        .map(this::hechoToDto)
        .collect(Collectors.toList());
  }

  @Override
  public List<SolicitudDeModificacionOutputDTO> obtenerSolicitudesPendientes() {
    return this.solicitudRepository.findAll()
        .stream()
        .filter(s -> PosibleEstado.PENDIENTE.equals(s.getEstadoRevisionActual()))
        .map(this::solicitudDeModificacionOutputDTO)
        .collect(Collectors.toList());
  }







  // DTOS CONVERTERS

  private SolicitudDeModificacionOutputDTO solicitudDeModificacionOutputDTO(SolicitudDeModificacion solicitud) {
    SolicitudDeModificacionOutputDTO solicitudDto = new SolicitudDeModificacionOutputDTO();
    solicitudDto.setId(solicitud.getId());
    solicitudDto.setIdHecho(solicitud.getHechoARevisar().getId());
    solicitudDto.setHechoModificado(hechoSnapToDto(solicitud.getHechoModificado()));
    solicitudDto.setFechaDeAlta(solicitud.getFechaDeAlta());
    solicitudDto.setEstadosRevision(this.estadosToDto(solicitud.getEstadosRevision()));
    solicitudDto.setSolicitante(this.contribuyenteToDto(solicitud.getSolicitante()));
    //solicitud.setHistorialModificados(solicitud.getHistorialModificados());
    return solicitudDto;
  }

  private List<SolicitudDeModificacionOutputDTO> solicitudesToDto(List<SolicitudDeModificacion> solis) {
    return solis.stream().map(this::solicitudDeModificacionOutputDTO).collect(Collectors.toList());
  }

  private EstadoRevisionDto estadosToDto(EstadoRevision estado) {
    EstadoRevisionDto estadoDto = new EstadoRevisionDto();
    estadoDto.setId(estado.getId());
    estadoDto.setEstadoRevision(estado.getEstadoRevision().name());
    estadoDto.setFechaDeRevision(estado.getFechaDeRevision());
    if (estado.getQuienReviso() != null) {
      estadoDto.setQuienReviso(this.administradorToDto(estado.getQuienReviso()));
    }
    if (estado.getComentarioSugerencia() != null) {
      estadoDto.setComentarioSugerencia(estado.getComentarioSugerencia());
    }
    return estadoDto;
  }

  private List<EstadoRevisionDto> estadosToDto(List<EstadoRevision> estados) {
    return estados.stream().map(this::estadosToDto).collect(Collectors.toList());
  }

  private AdministradorDto administradorToDto(Administrador administrador) {
    AdministradorDto administradorDto = new AdministradorDto();
    administradorDto.setId(administrador.getId());
    administradorDto.setNombre(administrador.getNombre());
    administradorDto.setApellido(administrador.getApellido());
    return administradorDto;
  }

  private Contribuyente contribuyenteFromDto(ContribuyenteDto contribuyenteDto) {
    Contribuyente contribuyente = this.contribuyenteRepository.findById(contribuyenteDto.getId()).orElse(new Contribuyente());

    if (contribuyente.getId() == null) {
      contribuyente.setId(contribuyenteDto.getId());
      contribuyente.setNombre(contribuyenteDto.getNombre());
      contribuyente.setApellido(contribuyenteDto.getApellido());
      contribuyente.setFechaNacimiento(contribuyenteDto.getFechaDeNacimiento());
      contribuyente.setEstaRegistrado(contribuyenteDto.getEstaRegistrado());
      this.contribuyenteRepository.save(contribuyente);
    }

    return contribuyente;
  }

  private ContribuyenteDto contribuyenteToDto(Contribuyente contribuyente) {
    ContribuyenteDto contribuyenteDto = new ContribuyenteDto();
    contribuyenteDto.setId(contribuyente.getId());
    contribuyenteDto.setNombre(contribuyente.getNombre());
    if (contribuyente.getApellido() != null) {
      contribuyenteDto.setApellido(contribuyente.getApellido());
    }
    if (contribuyente.getFechaNacimiento() != null) {
      contribuyenteDto.setFechaDeNacimiento(contribuyente.getFechaNacimiento());
    }
    contribuyenteDto.setEstaRegistrado(contribuyente.getEstaRegistrado());
    return contribuyenteDto;
  }


  private HechoOutputDTO hechoToDto(Hecho hecho) {
    HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
    hechoOutputDTO.setId(hecho.getId());
    hechoOutputDTO.setTitulo(hecho.getTitulo());
    hechoOutputDTO.setDescripcion(hecho.getDescripcion());
    hechoOutputDTO.setCategoria(hecho.getCategoria().getNombre());
    //hechoOutputDTO.setEtiquetasId(hecho.getEtiquetas().stream().map(Etiqueta::getId).collect(Collectors.toList()));
    hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
    hechoOutputDTO.setFechaDeCarga(hecho.getFechaDeCarga());
    var contenidoMultimedia = hecho.getContenidoMultimedia();
    if (contenidoMultimedia != null) {
      List<ContenidoMultimediaDto> multDto = new ArrayList<>();
      hecho.getContenidoMultimedia().forEach(c -> {
        var dto = this.multimediaToDto(c);
        multDto.add(dto);
      });
      hechoOutputDTO.setContenidoMultimedia(multDto);
    }
    hechoOutputDTO.setOrigen(hecho.getOrigen().name());

    hechoOutputDTO.setLatitud(hecho.getUbicacion().getCoordenadas().getLatitud());
    hechoOutputDTO.setLongitud(hecho.getUbicacion().getCoordenadas().getLongitud());
    hechoOutputDTO.setProvincia(hecho.getUbicacion().getProvincia());
    hechoOutputDTO.setLocalidad(hecho.getUbicacion().getLocalidad());
    hechoOutputDTO.setCalle(hecho.getUbicacion().getCalle());
    hechoOutputDTO.setAltura(hecho.getUbicacion().getAltura());


    var contribuyente = hecho.getContribuyente();
    hechoOutputDTO.setContribuyente(this.contribuyenteToDto(contribuyente));
    hechoOutputDTO.setEstaEliminado(hecho.getEstaEliminado());
    return hechoOutputDTO;
  }

  private ContenidoMultimediaDto multimediaToDto(ContenidoMultimedia contenidoMultimedia) {
    ContenidoMultimediaDto multimediaDto = new ContenidoMultimediaDto();
    multimediaDto.setId(contenidoMultimedia.getId());
    multimediaDto.setDescripcion(contenidoMultimedia.getDescripcion());
    multimediaDto.setPath(contenidoMultimedia.getPath());
    multimediaDto.setTipoContenido(this.tipoContenidoToDto(contenidoMultimedia.getTipoContenido()));
    return multimediaDto;
  }

  private String tipoContenidoToDto(TipoContenido tipoContenido) {
    if (tipoContenido == null) {
      return null;
    }
    return switch (tipoContenido) {
      case VIDEO -> "VIDEO";
      case TEXTO -> "TEXTO";
      case AUDIO -> "AUDIO";
      case FOTO -> "FOTO";
    };
  }

  private ContenidoMultimedia multimediaFromDto(ContenidoMultimediaDto contenidoMultimediaDto) {
    ContenidoMultimedia contenidoMultimedia = new ContenidoMultimedia();
    if (contenidoMultimediaDto.getId() != null && !contenidoMultimediaDto.getId().isBlank()) {
      contenidoMultimedia.setId(contenidoMultimediaDto.getId());
    } else {
      String extension = "";
      if (contenidoMultimediaDto.getPath() != null && contenidoMultimediaDto.getPath().contains(".")) {
        extension = contenidoMultimediaDto.getPath().substring(contenidoMultimediaDto.getPath().lastIndexOf('.'));
      }
      String generatedId = java.util.UUID.randomUUID() + extension;
      contenidoMultimedia.setId(generatedId);
    }
    contenidoMultimedia.setDescripcion(contenidoMultimediaDto.getDescripcion());
    contenidoMultimedia.setPath(contenidoMultimediaDto.getPath());
    contenidoMultimedia.setTipoContenido(this.tipoContenidoFromDto(contenidoMultimediaDto.getTipoContenido()));
    return contenidoMultimedia;
  }

  private TipoContenido tipoContenidoFromDto(String tipoContenido) {
    if (tipoContenido == null) {
      return null;
    }
    return switch (tipoContenido) {
      case "VIDEO" -> TipoContenido.VIDEO;
      case "TEXTO" -> TipoContenido.TEXTO;
      case "AUDIO" -> TipoContenido.AUDIO;
      case "FOTO" -> TipoContenido.FOTO;
      default -> null;
    };
  }

  private List<ContenidoMultimedia> multimediasFromDto(List<ContenidoMultimediaDto> contenidoMultimediaDto) {
    return contenidoMultimediaDto.stream().map(this::multimediaFromDto).collect(Collectors.toList());
  }


  private HechoSnapshot hechoSnapFromDto(HechoInputDTO hechoDto) {
    HechoSnapshot hechoSnapshot = new HechoSnapshot();

    if (hechoDto.getId() != null) {
      hechoSnapshot.setIdHechoOriginal(hechoDto.getId());
    }


    if (hechoDto.getTitulo() != null) {
      hechoSnapshot.setTitulo(hechoDto.getTitulo());
    }

    if (hechoDto.getDescripcion() != null) {
      hechoSnapshot.setDescripcion(hechoDto.getDescripcion());
    }

    if (hechoDto.getCategoria() != null) {
      hechoSnapshot.setCategoria(new Categoria(hechoDto.getCategoria()));
    }



    if (hechoDto.getLatitud() != null && hechoDto.getLongitud() != null) {
      Ubicacion ubicacion = new Ubicacion(new Coordenadas(hechoDto.getLatitud(), hechoDto.getLongitud()));
      hechoSnapshot.setUbicacion(ubicacion);

      if (hechoDto.getProvincia() != null) {
        hechoSnapshot.getUbicacion().setProvincia(hechoDto.getProvincia());
      }

      if (hechoDto.getLocalidad() != null) {
        hechoSnapshot.getUbicacion().setLocalidad(hechoDto.getLocalidad());
      }

      if (hechoDto.getCalle() != null && hechoDto.getAltura() != null) {
        hechoSnapshot.getUbicacion().setCalle(hechoDto.getCalle());
        hechoSnapshot.getUbicacion().setAltura(hechoDto.getAltura());
      }
    }

    if (hechoDto.getFechaAcontecimiento() != null) {
      hechoSnapshot.setFechaAcontecimiento(hechoDto.getFechaAcontecimiento());
    }

    if (hechoDto.getFechaDeCarga() != null) {
      hechoSnapshot.setFechaDeCarga(hechoDto.getFechaDeCarga());
    }

    hechoSnapshot.setOrigen(Origen.CONTRIBUYENTE);

    /*
    if (hechoDto.getEtiquetasId() != null) {
        hechoSnapshot.setEtiquetas(
            hechoDto.getEtiquetasId().stream()
                .filter(Objects::nonNull)
                .map(this.etiquetaRepository::findById)
                .filter(Objects::nonNull)
                .collect(Collectors.toList())
        );
    }
    */

    if (hechoDto.getContribuyente() != null) {
      hechoSnapshot.setContribuyente(this.contribuyenteFromDto(hechoDto.getContribuyente()));
    }

    if (hechoDto.getContenidoMultimedia() != null) {
      hechoDto.getContenidoMultimedia()
          .forEach(contenidoMultimediaDto -> {
            ContenidoMultimedia cm = this.multimediaFromDto(contenidoMultimediaDto);
            hechoSnapshot.agregarMultimedia(cm);
          });
    }

    if (hechoDto.getEstaEliminado() != null) {
      hechoSnapshot.setEstaEliminado(hechoDto.getEstaEliminado());
    }

    return hechoSnapshot;
  }

  private HechoOutputDTO hechoSnapToDto(HechoSnapshot hecho) {
    HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
    hechoOutputDTO.setId(hecho.getIdHechoOriginal());
    hechoOutputDTO.setTitulo(hecho.getTitulo());
    hechoOutputDTO.setDescripcion(hecho.getDescripcion());
    if (hecho.getCategoria() != null) {
      hechoOutputDTO.setCategoria(hecho.getCategoria().getNombre());
    }
    if (hecho.getEtiquetas() != null) {
      hechoOutputDTO.setEtiquetasId(hecho.getEtiquetas().stream().map(Etiqueta::getId).collect(Collectors.toList()));
    }
    hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
    hechoOutputDTO.setFechaDeCarga(hecho.getFechaDeCarga());
    var contenidoMultimedia = hecho.getContenidoMultimedia();
    if (contenidoMultimedia != null) {
      List<ContenidoMultimediaDto> multDto = new ArrayList<>();
      hecho.getContenidoMultimedia().forEach(c -> {
        var dto = this.multimediaToDto(c);
        multDto.add(dto);
      });
      hechoOutputDTO.setContenidoMultimedia(multDto);
    }
    hechoOutputDTO.setOrigen(hecho.getOrigen().name());
    hechoOutputDTO.setLatitud(hecho.getUbicacion().getCoordenadas().getLatitud());
    hechoOutputDTO.setLongitud(hecho.getUbicacion().getCoordenadas().getLongitud());
    hechoOutputDTO.setProvincia(hecho.getUbicacion().getProvincia());
    hechoOutputDTO.setLocalidad(hecho.getUbicacion().getLocalidad());
    hechoOutputDTO.setCalle(hecho.getUbicacion().getCalle());
    hechoOutputDTO.setAltura(hecho.getUbicacion().getAltura());

    var contribuyente = hecho.getContribuyente();
    if (contribuyente != null) {
      hechoOutputDTO.setContribuyente(this.contribuyenteToDto(contribuyente));
    }
    hechoOutputDTO.setEstaEliminado(hecho.getEstaEliminado());
    return hechoOutputDTO;
  }

}
