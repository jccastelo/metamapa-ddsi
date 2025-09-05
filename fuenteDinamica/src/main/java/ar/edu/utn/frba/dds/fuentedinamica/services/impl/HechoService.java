package ar.edu.utn.frba.dds.fuentedinamica.services.impl;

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
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuentedinamica.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HechoService implements IHechoService {

  @Autowired
  private IHechoRepository hechoRepository;

  @Override
  public List<HechoOutputDTO> obtenerTodosLosHechos() {
    return this.hechosToDto(this.hechoRepository.findAll());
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
//    hechoInputDTO.getCategoriasId().forEach(categoriaId -> {
//      var cat = this.categoriaRepository.findById(categoriaId);
//      hecho.agregarCategoria(cat);
//    }) TODO con la persistencia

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
    var contribuyenteDto = hechoInputDTO.getContribuyente();
    hecho.setContribuyente(new Contribuyente(contribuyenteDto.getNombre(), contribuyenteDto.getApellido(), contribuyenteDto.getFechaDeNacimiento(), contribuyenteDto.getEstaRegistrado()));

    if (hechoInputDTO.getContenidoMultimedia() != null) {
      hechoInputDTO.getContenidoMultimedia()
          .forEach(contenidoMultimediaDto -> {
            hecho.agregarMultimedia(this.multimediaFromDto(contenidoMultimediaDto));
          });
    }


    this.hechoRepository.save(hecho);

    return this.hechoToDto(hecho);
  }

  private List<HechoOutputDTO> hechosToDto(List<Hecho> hechos) {
    return hechos.stream().map(this::hechoToDto).collect(Collectors.toList());
  }

  private HechoOutputDTO hechoToDto(Hecho hecho) {
    HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
    hechoOutputDTO.setId(hecho.getId());
    hechoOutputDTO.setTitulo(hecho.getTitulo());
    hechoOutputDTO.setDescripcion(hecho.getDescripcion());
    hechoOutputDTO.setCategoriasId(hecho.getCategorias().stream().map(Categoria::getId).collect(Collectors.toList()));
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
    hechoOutputDTO.setContribuyente(new ContribuyenteDto(contribuyente.getNombre(), contribuyente.getApellido(), contribuyente.getFechaNacimiento(), contribuyente.getEstaRegistrado()));
    hechoOutputDTO.setEstaEliminado(hecho.getEstaEliminado());
    return hechoOutputDTO;
  }

  private ContenidoMultimediaDto multimediaToDto(ContenidoMultimedia contenidoMultimedia) {
    ContenidoMultimediaDto multimediaDto = new ContenidoMultimediaDto();
    multimediaDto.setDescripcion(contenidoMultimedia.getDescripcion());
    multimediaDto.setPath(contenidoMultimedia.getPath());
    multimediaDto.setTipoContenido(this.tipoContenidoToDto(contenidoMultimedia.getTipoContenido()));
    return multimediaDto;
  }

  private String tipoContenidoToDto(TipoContenido tipoContenido) {
    return switch (tipoContenido) {
      case VIDEO -> "Video";
      case TEXTO -> "Texto";
      case AUDIO -> "Audio";
      case FOTO -> "Foto";
      default -> null;
    };
  }

  private ContenidoMultimedia multimediaFromDto(ContenidoMultimediaDto contenidoMultimediaDto) {
    ContenidoMultimedia contenidoMultimedia = new ContenidoMultimedia();
    contenidoMultimedia.setDescripcion(contenidoMultimediaDto.getDescripcion());
    contenidoMultimedia.setPath(contenidoMultimediaDto.getPath());
    contenidoMultimedia.setTipoContenido(this.tipoContenidoFromDto(contenidoMultimediaDto.getTipoContenido()));
    return contenidoMultimedia;
  }

  private TipoContenido tipoContenidoFromDto(String tipoContenido) {
    return switch (tipoContenido) {
      case "Video" -> TipoContenido.VIDEO;
      case "Texto" -> TipoContenido.TEXTO;
      case "Audio" -> TipoContenido.AUDIO;
      case "Foto" -> TipoContenido.FOTO;
      default -> null;
    };
  }
}
