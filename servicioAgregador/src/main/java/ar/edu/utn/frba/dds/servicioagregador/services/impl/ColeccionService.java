package ar.edu.utn.frba.dds.servicioagregador.services.impl;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.CriterioCategoria;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.CriterioDePertenencia;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.CriterioFecha;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.CriterioUbicacion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.ICriterioDePertenencia;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Archivo;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteDescriptor;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteDinamica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteEstatica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Ubicacion;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.FuenteDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.criteriosDePertenencia.CriterioCategoriaDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.criteriosDePertenencia.CriterioFechaDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.criteriosDePertenencia.CriterioPertenenciaDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.criteriosDePertenencia.CriterioUbicacionDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputListDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.ColeccionOutputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.ICategoriaRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IColeccionRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IEtiquetaRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.impl.CategoriaRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.impl.ColeccionRepository;
import ar.edu.utn.frba.dds.servicioagregador.services.IColeccionService;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class ColeccionService implements IColeccionService {
  private final IColeccionRepository coleccionRepository;
  private final ICategoriaRepository categoriaRepository;
  private  IEtiquetaRepository etiquetaRepository;
  private final WebClient webClientEstatica;
  private final WebClient webClientDinamica;
  private final WebClient webClientProxy;

  //private final IFuenteRepository fuenteRepository;

  public ColeccionService(ColeccionRepository coleccionRepository, CategoriaRepository categoriaRepository) {
    this.coleccionRepository = coleccionRepository;
    this.categoriaRepository = categoriaRepository;
    this.webClientEstatica = WebClient.builder().baseUrl("//localhost:8080/fuenteEstatica").build();
    this.webClientDinamica = WebClient.builder().baseUrl("//localhost:8081/fuenteDinamica").build();
    this.webClientProxy = WebClient.builder().baseUrl("//localhost:8082/fuenteProxy").build();
  }

  @Override
  public ColeccionOutputDTO crearColeccion(ColeccionInputDTO coleccionDTO) {
    // Crea colección
    var coleccionCreada = new Coleccion(coleccionDTO.getNombre());
    coleccionCreada.setDescripcion(coleccionDTO.getDescripcion());

    // Crea criterio
    var criterioDePertenencia = new CriterioDePertenencia();
    for (CriterioPertenenciaDTO criterioDTO : coleccionDTO.getCriterios()) {
      if (criterioDTO instanceof CriterioCategoriaDTO catDTO) {
        criterioDePertenencia.agregarCriterio(new CriterioCategoria(this.categoriaRepository.findById(catDTO.getCategoriaId())));
      } else if (criterioDTO instanceof CriterioFechaDTO fechaDTO) {
        criterioDePertenencia.agregarCriterio(new CriterioFecha(LocalDate.parse(fechaDTO.getFechaInicial(), DateTimeFormatter.ofPattern("dd-MM-yyyy")),
            LocalDate.parse(fechaDTO.getFechaFinal(), DateTimeFormatter.ofPattern("dd-MM-yyyy"))));
      } else if (criterioDTO instanceof CriterioUbicacionDTO ubiDTO) {
        criterioDePertenencia.agregarCriterio(new CriterioUbicacion(new Ubicacion(new Coordenadas(ubiDTO.getLatitud(), ubiDTO.getLongitud()))));
      } else {
        throw new IllegalArgumentException("Formato de criterio incorrecto.");
      }
    }
    coleccionCreada.setCriterioDePertenencia(criterioDePertenencia);

    // Encuentra y agrega las fuentes
    for (var fuente : coleccionDTO.getFuentes()) {
      switch (fuente.getTipo()) {
        case "estatica":
          var fuenteEstatica = new FuenteEstatica(Archivo
              .builder()
              .nombre(fuente.getArchivo())
              .build());
          coleccionCreada.agregarFuente(fuenteEstatica);
        case "dinamica":
          var fuenteDinamica = new FuenteDinamica();
          coleccionCreada.agregarFuente(fuenteDinamica);
        case "proxy":
          var fuenteProxy = new FuenteProxy(fuente.getProxy());
          coleccionCreada.agregarFuente(fuenteProxy);
        default:
          throw new IllegalArgumentException("Formato de fuente incorrecto.");
      }
    }

    for (var fuente : coleccionCreada.getFuentes()) {
      if (fuente instanceof FuenteEstatica) {
        List<HechoInputDTO> hechosDTO;
        hechosDTO = webClientEstatica
            .get()
            .uri("/fuenteEstatica/{id}/hechos", ((FuenteEstatica) fuente).getArchivo())
            .retrieve()
            .bodyToMono(HechoInputListDTO.class)
            .map(HechoInputListDTO::getHechos)
            .block();

        for (HechoInputDTO hechoDTO : hechosDTO) {
          Hecho hecho = Hecho.builder()
                  .titulo(hechoDTO.getTitulo())
                  .descripcion(hechoDTO.getDescripcion())
                  .categorias(hechoDTO.getCategoriasId()
                      .stream()
                      .map(categoriaRepository::findById)
                      .collect(Collectors.toList()))
                  .ubicacion(new Ubicacion(new Coordenadas(hechoDTO.getLatitud(), hechoDTO.getLongitud())))
                  .fechaAcontecimiento(LocalDate.parse(hechoDTO.getFechaAcontecimiento()))
                  .fechaDeCarga(LocalDate.parse(hechoDTO.getFechaDeCarga()))
                  .origen(this.matchearOrigen(hechoDTO.getOrigen()))
                  .etiquetas(hechoDTO.getEtiquetasId()
                      .stream()
                      .map(etiquetaId -> etiquetaRepository.findById(etiquetaId))
                      .collect(Collectors.toList()))
                  .archivoOrigen(Archivo.builder().nombre(hechoDTO.getArchivoOrigen()).build())
                  .build();
          coleccionCreada.agregarHecho(hecho);
        }
      }
      //TODO: completar para dinamica y proxy
    }
    this.coleccionRepository.save(coleccionCreada);
    return this.coleccionOutputDto(coleccionCreada);
  }

  private ColeccionOutputDTO coleccionOutputDto(Coleccion coleccion) {
    ColeccionOutputDTO coleccionOutputDTO = new ColeccionOutputDTO();
    coleccionOutputDTO.setId(coleccion.getId());
    coleccionOutputDTO.setNombre(coleccion.getTitulo());
    coleccionOutputDTO.setDescripcion(coleccion.getDescripcion());
    coleccionOutputDTO.setCriterios(this.criteriosToDto(coleccion.getCriterioDePertenencia()));
    coleccionOutputDTO.setFuentes(this.fuentesToDto(coleccion.getFuentes()));
    return coleccionOutputDTO;
  }

  private Origen matchearOrigen(String origen){
    return switch (origen) {
      case "MANUAL" -> Origen.MANUAL;
      case "DATASET" -> Origen.DATASET;
      case "CONTRIBUYENTE" -> Origen.CONTRIBUYENTE;
      default -> null;
    };
  }

  private List<CriterioPertenenciaDTO> criteriosToDto(CriterioDePertenencia criterioDePertenencia) {
    List<CriterioPertenenciaDTO> criteriosDto = new ArrayList<>();
    for (ICriterioDePertenencia criterio : criterioDePertenencia.getCriterios()) {
      if (criterio instanceof CriterioCategoria criterioCat) {
        CriterioCategoriaDTO categoriaDto = new CriterioCategoriaDTO();
        categoriaDto.setCategoriaId(criterioCat.getCategoriaId());
        categoriaDto.setTipo("categoria");
        criteriosDto.add(categoriaDto);
      } else if (criterio instanceof CriterioFecha criterioFecha) {
        CriterioFechaDTO fechaDto = new CriterioFechaDTO();
        fechaDto.setTipo("fecha");
        fechaDto.setFechaInicial(criterioFecha.getFechaInicial().toString());
        fechaDto.setFechaFinal(criterioFecha.getFechaFinal().toString());
        criteriosDto.add(fechaDto);
      } else if (criterio instanceof CriterioUbicacion criterioUbicacion) {
        CriterioUbicacionDTO ubicacionDto = new CriterioUbicacionDTO();
        ubicacionDto.setTipo("ubicacion");
        ubicacionDto.setLatitud(criterioUbicacion.getLatitud());
        ubicacionDto.setLongitud(criterioUbicacion.getLongitud());
        criteriosDto.add(ubicacionDto);
      } else {
        throw new IllegalArgumentException("Formato de criterio incorrecto.");
      }
    }
    return criteriosDto;
  }

  private List<FuenteDTO> fuentesToDto(List<Fuente> fuentes) {
    List<FuenteDTO> fuentesDto = new ArrayList<>();
    for (Fuente fuente : fuentes) {
      fuentesDto.add(fuenteToDto(fuente));
    }
    return fuentesDto;
  }

  private FuenteDTO fuenteToDto(Fuente fuente) {
    FuenteDTO fuenteDto = new FuenteDTO();
    fuenteDto.setTipo(fuente.getTipo());
    if  (fuente instanceof FuenteEstatica) {
      fuenteDto.setArchivo(((FuenteEstatica) fuente).getArchivo().getNombre());
    } else if (fuente instanceof FuenteProxy) {
      fuenteDto.setProxy(((FuenteProxy) fuente).getProxy());
    }
    return fuenteDto;
  }


  public Mono<Void> refrescarColecciones() {

    FuenteDinamica fuenteDinamica = new FuenteDinamica();
    FuenteEstatica fuenteEstatica = new FuenteEstatica();

    List<Hecho> hechosDinamicosActualizados = obtenerHechosRecientes(webClientDinamica, "localhost:8081/fuenteDinamica").collectList().block();
    this.coleccionRepository.findByFuente(fuenteDinamica)
        .forEach(coleccion -> hechosDinamicosActualizados.forEach(coleccion::agregarHecho));

    List<Hecho> hechosEstaticosActualizados = obtenerHechosRecientes(webClientEstatica, "localhost:8080/fuenteEstatica").collectList().block();
    this.coleccionRepository.findByFuente(fuenteEstatica)
        .forEach(coleccion -> hechosEstaticosActualizados.forEach(coleccion::agregarHecho));

    return Mono.empty();
  }

  private Flux<Hecho> obtenerHechosRecientes(WebClient webClient, String baseUrl) {
    LocalDateTime fechaAlta = LocalDateTime.now().minusHours(1);
    String fechaAltaStr = fechaAlta.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME); //año-mes-diaThora
    String path = baseUrl + "/hechos";

    return webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path(path)
            .queryParam("fechaAlta", fechaAltaStr)
            .build())
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .map(hechoDTO -> Hecho.builder()
            .titulo(hechoDTO.getTitulo())
            .build());
  }
}

