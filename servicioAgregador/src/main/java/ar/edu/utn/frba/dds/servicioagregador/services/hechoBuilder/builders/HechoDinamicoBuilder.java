package ar.edu.utn.frba.dds.servicioagregador.services.hechoBuilder.builders;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia.ContenidoMultimedia;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia.TipoContenido;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteDinamica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Ubicacion;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.ICategoriaRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IEtiquetaRepository;
import ar.edu.utn.frba.dds.servicioagregador.services.hechoBuilder.HechoBuilderStrategy;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class HechoDinamicoBuilder implements HechoBuilderStrategy {
  private final ICategoriaRepository categoriaRepository;
  private final IEtiquetaRepository etiquetaRepository;

  public HechoDinamicoBuilder(ICategoriaRepository categoriaRepository, IEtiquetaRepository etiquetaRepository) {
    this.categoriaRepository = categoriaRepository;
    this.etiquetaRepository = etiquetaRepository;
  }


  @Override
  public List<Hecho> construirHechos(List<HechoInputDTO> hechosInputDto) {
    return hechosInputDto
        .stream()
        .map(hechoDto -> Hecho.builder()
            .titulo(hechoDto.getTitulo())
            .descripcion(hechoDto.getDescripcion())
            .categoria(this.categoriaRepository.findCategoriaByNombre(hechoDto.getCategoria()))
            .ubicacion(new Ubicacion(new Coordenadas(hechoDto.getLatitud(), hechoDto.getLongitud())))
            .fechaAcontecimiento(hechoDto.getFechaAcontecimiento())
            .fechaDeCarga(hechoDto.getFechaDeCarga())
            .origen(this.matchearOrigen(hechoDto.getOrigen()))
            .etiquetas(hechoDto.getEtiquetasId()
                .stream()
                .map(this.etiquetaRepository::findEtiquetaById)
                .collect(Collectors.toList()))
            .contribuyente(Contribuyente.builder()
                .nombre(hechoDto
                    .getContribuyente()
                    .getNombre())
                .apellido(hechoDto
                    .getContribuyente()
                    .getApellido())
                .fechaNacimiento(hechoDto
                    .getContribuyente()
                    .getFechaDeNacimiento())
                .build())
            .contenidoMultimedia(
                hechoDto.getContenidoMultimedia().stream()
                    .map(dto -> ContenidoMultimedia.builder()
                        .path(dto.getPath())
                        .descripcion(dto.getDescripcion())
                        .tipoContenido(this.tipoContenidoFromDto(dto.getTipoContenido()))
                        .build()
                    )
                    .collect(Collectors.toList()))
            .build())
        .collect(Collectors.toList());
  }

  @Override
  public boolean soporta(Fuente fuente) {
    return fuente instanceof FuenteDinamica;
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