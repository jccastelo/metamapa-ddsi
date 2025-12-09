package ar.edu.utn.frba.dds.fuentedinamica.services.impl;

import static ar.edu.utn.frba.dds.fuentedinamica.models.repositories.specs.HechoSpecifications.categoriaNombreEquals;
import static ar.edu.utn.frba.dds.fuentedinamica.models.repositories.specs.HechoSpecifications.fechaAcontecimientoBetween;
import static ar.edu.utn.frba.dds.fuentedinamica.models.repositories.specs.HechoSpecifications.localidadEquals;
import static ar.edu.utn.frba.dds.fuentedinamica.models.repositories.specs.HechoSpecifications.provinciaEquals;
import static org.springframework.data.jpa.domain.Specification.where;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Categoria;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Etiqueta;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.contenidoMultimedia.ContenidoMultimedia;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.contenidoMultimedia.TipoContenido;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.ubicacion.Ubicacion;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContribuyenteDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.FiltroDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IContribuyenteRepository;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IMultimediaRepository;
import ar.edu.utn.frba.dds.fuentedinamica.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HechoService implements IHechoService {

  @Autowired
  private IHechoRepository hechoRepository;

  @Autowired
  private IMultimediaRepository multimediaRepository;

  @Autowired
  private IContribuyenteRepository contribuyenteRepository;

  @Value("${multimedia.upload.dir}")
  private String uploadDir;

  @Override
  public List<HechoOutputDTO> obtenerTodosLosHechos() {
    return this.hechosToDto(this.hechoRepository.findAll());
  }

  @Override
  public List<HechoOutputDTO> obtenerHechosPorFiltros(FiltroDto filtros) {
    var spec = where(categoriaNombreEquals(filtros.getCategoria()))
        .and(fechaAcontecimientoBetween(filtros.getFechaDesde(), filtros.getFechaHasta()))
        .and(provinciaEquals(filtros.getProvincia()))
        .and(localidadEquals(filtros.getLocalidad()));

    return hechoRepository.findAll(spec).stream().map(this::hechoToDto).collect(Collectors.toList());
  }

  @Override
  public List<HechoOutputDTO> obtenerLosHechosDesde(LocalDateTime fecha) {
    return this.hechosToDto(this.hechoRepository.findHechosByFechaDeCargaAfter(fecha));
  }

  @Override
  public HechoOutputDTO obtenerPorId(String id) {
    var hechoOpt = this.hechoRepository.findById(id);

    Hecho hecho = hechoOpt.orElseThrow(() ->
        new RuntimeException("Hecho no encontrado con id: " + id));

    return this.hechoToDto(hecho);
  }

  @Override
  public HechoOutputDTO eliminarHecho(String hechoId, Boolean estaEliminado) {
    var hechoOpt = this.hechoRepository.findById(hechoId);

    Hecho hecho = hechoOpt.orElseThrow(() ->
        new RuntimeException("Hecho no encontrado con id: " + hechoId));

    hecho.setEstaEliminado(estaEliminado);
    this.hechoRepository.save(hecho);
    return this.hechoToDto(hecho);
  }

  @Override
  public HechoOutputDTO crearHecho(HechoInputDTO hechoInputDTO) {
    var hecho = new Hecho();
    hecho.setTitulo(hechoInputDTO.getTitulo());
    hecho.setDescripcion(hechoInputDTO.getDescripcion());
    hecho.setCategoria(new Categoria(hechoInputDTO.getCategoria()));
    Ubicacion ubicacion = new Ubicacion();
    ubicacion.setCoordenadas(new Coordenadas(hechoInputDTO.getLatitud(), hechoInputDTO.getLongitud()));
    if (hechoInputDTO.getProvincia() != null) {
      ubicacion.setProvincia(hechoInputDTO.getProvincia());
      if (hechoInputDTO.getLocalidad() != null && hechoInputDTO.getCalle() != null && hechoInputDTO.getAltura() != null) {
        ubicacion.setLocalidad(hechoInputDTO.getLocalidad());
        ubicacion.setCalle(hechoInputDTO.getCalle());
        ubicacion.setAltura(hechoInputDTO.getAltura());
      }
    }
    hecho.setUbicacion(ubicacion);

    hecho.setFechaAcontecimiento(hechoInputDTO.getFechaAcontecimiento());

    ContribuyenteDto contribuyenteDto = hechoInputDTO.getContribuyente();
    Contribuyente contribuyente = this.contribuyenteRepository.findById(contribuyenteDto.getId()).orElse(new Contribuyente());
    if (contribuyente.getId() == null) {
      contribuyente.setId(contribuyenteDto.getId());
      contribuyente.setNombre(contribuyenteDto.getNombre());
      contribuyente.setApellido(contribuyenteDto.getApellido());
      contribuyente.setFechaNacimiento(contribuyenteDto.getFechaDeNacimiento());
      contribuyente.setEstaRegistrado(contribuyenteDto.getEstaRegistrado());
      this.contribuyenteRepository.save(contribuyente);
    }
    hecho.setContribuyente(contribuyente);

    if (hechoInputDTO.getContenidoMultimedia() != null) {
      hechoInputDTO.getContenidoMultimedia()
          .forEach(contenidoMultimediaDto -> {
            ContenidoMultimedia cm = this.multimediaFromDto(contenidoMultimediaDto);
            hecho.agregarMultimedia(cm);
          });
    }


    this.hechoRepository.save(hecho);

    return this.hechoToDto(hecho);
  }


  @Override
  public ContenidoMultimediaDto subirContenidoMultimedia(MultipartFile file) {
    if (file == null || file.isEmpty()) {
      throw new IllegalArgumentException("El archivo multimedia está vacío");
    }

    try {
      java.nio.file.Path uploadPath = java.nio.file.Paths.get(uploadDir).toAbsolutePath().normalize();
      java.nio.file.Files.createDirectories(uploadPath);

      String originalFilename = file.getOriginalFilename();
      String extension = "";
      if (originalFilename != null && originalFilename.contains(".")) {
        extension = originalFilename.substring(originalFilename.lastIndexOf('.'));
      }

      String uniqueName = java.util.UUID.randomUUID() + extension;
      java.nio.file.Path targetPath = uploadPath.resolve(uniqueName);

      file.transferTo(targetPath.toFile());

      String logicalPath = "multimedia/hechos/" + uniqueName;

      ContenidoMultimediaDto dto = new ContenidoMultimediaDto();
      dto.setId(uniqueName);
      dto.setPath(logicalPath);
      dto.setDescripcion("");
      dto.setTipoContenido("FOTO"); // TODO -> DETECTAR QUE TIPO ES AUTOMATICAMENTE
      return dto;
    } catch (Exception e) {
      throw new RuntimeException("Error al guardar archivo multimedia", e);
    }
  }

  @Override
  public HechoOutputDTO obtenerHechoPorId(String id) {
    var hechoOpt = this.hechoRepository.findById(id);

    Hecho hecho = hechoOpt.orElseThrow(() ->
        new RuntimeException("Hecho no encontrado con id: " + id));

    return this.hechoToDto(hecho);
  }






  // METODOS PRIVADOS

  private List<HechoOutputDTO> hechosToDto(List<Hecho> hechos) {
    return hechos.stream().map(this::hechoToDto).collect(Collectors.toList());
  }

  private HechoOutputDTO hechoToDto(Hecho hecho) {
    HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
    hechoOutputDTO.setId(hecho.getId());
    hechoOutputDTO.setTitulo(hecho.getTitulo());
    hechoOutputDTO.setDescripcion(hecho.getDescripcion());
    hechoOutputDTO.setCategoria(hecho.getCategoria().getNombre());
    hechoOutputDTO.setEtiquetasId(hecho.getEtiquetas().stream().map(Etiqueta::getId).collect(Collectors.toList()));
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
    hechoOutputDTO.setContribuyente(new ContribuyenteDto(
        contribuyente.getId(),
        contribuyente.getNombre(),
        contribuyente.getApellido(),
        contribuyente.getFechaNacimiento(),
        contribuyente.getEstaRegistrado()));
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
    return switch (tipoContenido) {
      case VIDEO -> "VIDEO";
      case TEXTO -> "TEXTO";
      case AUDIO -> "AUDIO";
      case FOTO -> "FOTO";
      default -> null;
    };
  }

  private ContenidoMultimedia multimediaFromDto(ContenidoMultimediaDto contenidoMultimediaDto) {
    var id = contenidoMultimediaDto.getId();
    ContenidoMultimedia contenidoMultimedia = this.multimediaRepository.findById(id).orElse(new ContenidoMultimedia());
    if (contenidoMultimedia.getId() == null) {
      contenidoMultimedia.setId(id);
    }
    contenidoMultimedia.setDescripcion(contenidoMultimediaDto.getDescripcion());
    contenidoMultimedia.setPath(contenidoMultimediaDto.getPath());
    contenidoMultimedia.setTipoContenido(this.tipoContenidoFromDto(contenidoMultimediaDto.getTipoContenido()));
    this.multimediaRepository.save(contenidoMultimedia);
    return contenidoMultimedia;
  }

  private TipoContenido tipoContenidoFromDto(String tipoContenido) {
    return switch (tipoContenido) {
      case "VIDEO" -> TipoContenido.VIDEO;
      case "TEXTO" -> TipoContenido.TEXTO;
      case "AUDIO" -> TipoContenido.AUDIO;
      case "FOTO" -> TipoContenido.FOTO;
      default -> null;
    };
  }
}
