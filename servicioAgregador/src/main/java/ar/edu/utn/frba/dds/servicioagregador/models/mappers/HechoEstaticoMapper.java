package ar.edu.utn.frba.dds.servicioagregador.models.mappers;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Archivo;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Ubicacion;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.ICategoriaRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IEtiquetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class HechoEstaticoMapper implements HechoMapper {
  @Autowired
  private ICategoriaRepository categoriaRepository;
  @Autowired
  private IEtiquetaRepository etiquetaRepository;

  @Override
  public Hecho mapearHecho(HechoInputDTO hechoDto) {
    Hecho.HechoBuilder builder = Hecho.builder();

    if (hechoDto.getId() != null) {
      builder.id(hechoDto.getId());
    }

    if (hechoDto.getTitulo() != null)
      builder.titulo(hechoDto.getTitulo());

    if (hechoDto.getDescripcion() != null)
      builder.descripcion(hechoDto.getDescripcion());

    if (hechoDto.getCategoria() != null)
      builder.categoria(this.categoriaRepository.findCategoriaByNombre(hechoDto.getCategoria()));

    if (hechoDto.getLatitud() != null && hechoDto.getLongitud() != null)
      builder.ubicacion(
          new Ubicacion(new Coordenadas(hechoDto.getLatitud(), hechoDto.getLongitud()))
      );

    if (hechoDto.getFechaAcontecimiento() != null)
      builder.fechaAcontecimiento(hechoDto.getFechaAcontecimiento());

    if (hechoDto.getFechaDeCarga() != null)
      builder.fechaDeCarga(hechoDto.getFechaDeCarga());

    if (hechoDto.getOrigen() != null)
      builder.origen(this.matchearOrigen(hechoDto.getOrigen()));

    if (hechoDto.getEtiquetasId() != null)
      builder.etiquetas(
          hechoDto.getEtiquetasId().stream()
              .filter(Objects::nonNull)
              .map(this.etiquetaRepository::findEtiquetaById)
              .filter(Objects::nonNull)
              .collect(Collectors.toList())
      );

    builder.archivoOrigen(new Archivo(hechoDto.getArchivoOrigen().getId(),
        hechoDto.getArchivoOrigen().getNombre())).build();

    builder.estaEliminado(hechoDto.getEstaEliminado());

    return builder.build();
  }

  private Origen matchearOrigen(String origen) {
    return switch (origen) {
      case "MANUAL" -> Origen.MANUAL;
      case "DATASET" -> Origen.DATASET;
      case "CONTRIBUYENTE" -> Origen.CONTRIBUYENTE;
      default -> null;
    };
  }
}
