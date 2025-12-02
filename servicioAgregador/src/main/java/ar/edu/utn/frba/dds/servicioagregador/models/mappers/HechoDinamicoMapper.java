package ar.edu.utn.frba.dds.servicioagregador.models.mappers;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Categoria;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia.ContenidoMultimedia;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia.TipoContenido;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Ubicacion;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.ICategoriaRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IContribuyenteRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IEtiquetaRepository;
import ar.edu.utn.frba.dds.servicioagregador.services.INormalizadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class HechoDinamicoMapper implements HechoMapper {

  @Autowired
  private ICategoriaRepository categoriaRepository;

  @Autowired
  private IEtiquetaRepository etiquetaRepository;

  @Autowired
  private IContribuyenteRepository contribuyenteRepository;

  @Autowired
  private INormalizadorService normalizadorService;

  @Override
  public Hecho mapearHecho(HechoInputDTO hechoDto) {
    Hecho hecho = new Hecho();

    if (hechoDto.getId() != null) {
      hecho.setId(hechoDto.getId());
    }

    if (hechoDto.getTitulo() != null) {
      hecho.setTitulo(hechoDto.getTitulo());
    }

    if (hechoDto.getDescripcion() != null) {
      hecho.setDescripcion(hechoDto.getDescripcion());
    }

    if (hechoDto.getCategoria() != null) {
      var categoriaStr = this.normalizadorService.normalizarCategoria(hechoDto.getCategoria());
      Categoria categoria = this.categoriaRepository.findByNombre(categoriaStr).orElse(null);
      if (categoria != null) {
        hecho.setCategoria(categoria);
      }
    }

    Ubicacion ubicacion = new Ubicacion();

    if (hechoDto.getLatitud() != null && hechoDto.getLongitud() != null) {
      ubicacion.setCoordenadas(new Coordenadas(hechoDto.getLatitud(), hechoDto.getLongitud()));
      hecho.setUbicacion(ubicacion);
    }

    if (hechoDto.getProvincia() != null) {
      ubicacion.setProvincia(this.normalizadorService.normalizarProvincia(hechoDto.getProvincia()));
    }

    if (hechoDto.getLocalidad() != null) {
      ubicacion.setLocalidad(this.normalizadorService.normalizarLocalidad(hechoDto.getLocalidad()));
    }

    if (hechoDto.getCalle() != null && hechoDto.getAltura() != null) {
      ubicacion.setCalle(hechoDto.getCalle());
      ubicacion.setAltura(hechoDto.getAltura());
    }

    if (hechoDto.getFechaAcontecimiento() != null) {
      hecho.setFechaAcontecimiento(hechoDto.getFechaAcontecimiento());
    }

    if (hechoDto.getFechaDeCarga() != null) {
      hecho.setFechaDeCarga(hechoDto.getFechaDeCarga());
    }

    if (hechoDto.getOrigen() != null) {
      hecho.setOrigen(this.matchearOrigen(hechoDto.getOrigen()));
    }

//    if (hechoDto.getEtiquetasId() != null) {
//      hecho.setEtiquetas(
//          hechoDto.getEtiquetasId().stream()
//              .filter(Objects::nonNull)
//              .map(this.etiquetaRepository::findEtiquetaById)
//              .filter(Objects::nonNull)
//              .collect(Collectors.toList())
//      );
//    }

    if (hechoDto.getContribuyente() != null) {
      Contribuyente contribuyente = this.contribuyenteRepository.findById(hechoDto.getContribuyente().getId()).orElse(new Contribuyente());
      if (contribuyente.getId() == null) {
        contribuyente.setId(hechoDto.getContribuyente().getId());
        contribuyente.setNombre(hechoDto.getContribuyente().getNombre());
        contribuyente.setApellido(hechoDto.getContribuyente().getApellido());
        contribuyente.setFechaNacimiento(hechoDto.getContribuyente().getFechaDeNacimiento());
        this.contribuyenteRepository.save(contribuyente);
      }

      hecho.setContribuyente(contribuyente);
    }

    if (hechoDto.getContenidoMultimedia() != null) {
      hecho.setContenidoMultimedia(
          hechoDto.getContenidoMultimedia().stream()
              .map(dto -> {
                ContenidoMultimedia cm = new ContenidoMultimedia();
                cm.setId(dto.getId());
                cm.setPath(dto.getPath());
                cm.setDescripcion(dto.getDescripcion());
                cm.setTipoContenido(this.tipoContenidoFromDto(dto.getTipoContenido()));
                return cm;
              }).collect(Collectors.toList())
      );
    }

    hecho.setEstaEliminado(hechoDto.getEstaEliminado());

    return hecho;
  }



  private Origen matchearOrigen(String origen) {
    return switch (origen) {
      case "MANUAL" -> Origen.MANUAL;
      case "DATASET" -> Origen.DATASET;
      case "CONTRIBUYENTE" -> Origen.CONTRIBUYENTE;
      default -> null;
    };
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
