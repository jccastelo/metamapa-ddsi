package ar.edu.utn.frba.dds.servicioagregador.models.mappers;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia.ContenidoMultimedia;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.TipoFuente;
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
public class HechoDinamicoMapper implements HechoMapper {
  @Autowired
  private ICategoriaRepository categoriaRepository;
  @Autowired
  private IEtiquetaRepository etiquetaRepository;

//  @Override
//  public Hecho mapearHecho(HechoInputDTO hechoDto) {
//    return Hecho.builder()
//        .titulo(hechoDto.getTitulo())
//        .descripcion(hechoDto.getDescripcion())
//        .categorias(hechoDto.getCategoriasId()
//            .stream()
//            .map(this.categoriaRepository::findById)
//            .collect(Collectors.toList()))
//        .ubicacion(new Ubicacion(new Coordenadas(hechoDto.getLatitud(), hechoDto.getLongitud())))
//        .fechaAcontecimiento(hechoDto.getFechaAcontecimiento())
//        .fechaDeCarga(hechoDto.getFechaDeCarga())
//        .origen(this.matchearOrigen(hechoDto.getOrigen()))
//        .tipoFuente(TipoFuente.DINAMICA)
//        .etiquetas(hechoDto.getEtiquetasId()
//            .stream()
//            .map(this.etiquetaRepository::findById)
//            .collect(Collectors.toList()))
//        .contribuyente(Contribuyente.builder()
//            .nombre(hechoDto
//                .getContribuyente()
//                .getNombre())
//            .build()) //TODO los demas atributos
//        .contenidoMultimedia(ContenidoMultimedia.builder()
//            .path(hechoDto.getContenidoMultimedia().getPath())
//            .descripcion(hechoDto.getContenidoMultimedia().getDescripcion())
//            .build())
//        .build();
//  }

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

    if (hechoDto.getCategoriasId() != null)
      builder.categorias(
          hechoDto.getCategoriasId().stream()
              .filter(Objects::nonNull)
              .map(this.categoriaRepository::findById)
              .filter(Objects::nonNull)
              .collect(Collectors.toList())
      );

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

    builder.tipoFuente(TipoFuente.DINAMICA);

    if (hechoDto.getEtiquetasId() != null)
      builder.etiquetas(
          hechoDto.getEtiquetasId().stream()
              .filter(Objects::nonNull)
              .map(this.etiquetaRepository::findById)
              .filter(Objects::nonNull)
              .collect(Collectors.toList())
      );

    if (hechoDto.getContribuyente() != null)
      builder.contribuyente(
          Contribuyente.builder()
              .nombre(hechoDto.getContribuyente().getNombre())
              .apellido(hechoDto.getContribuyente().getApellido())
              .fechaNacimiento(hechoDto.getContribuyente().getFechaDeNacimiento())
              .build()
      );

    if (hechoDto.getContenidoMultimedia() != null)
      builder.contenidoMultimedia(
          ContenidoMultimedia.builder()
              .path(hechoDto.getContenidoMultimedia().getPath())
              .descripcion(hechoDto.getContenidoMultimedia().getDescripcion())
              .build()
      );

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
