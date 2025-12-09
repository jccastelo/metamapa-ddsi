package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Archivo;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.CriterioFuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoEstaticoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class FuenteEstaticaAdapter {
  private WebClient webClient;

  private String baseUrl;

  @Autowired
  private HechoEstaticoMapper mapper;

  public FuenteEstaticaAdapter(@Value("${url.fuente.estatica}") String baseUrl) {
    this.baseUrl = baseUrl;
    this.webClient = WebClient.create(this.baseUrl);
  }

  public List<Hecho> importarHechos(Archivo archivo, Fuente fuenteEstatica, CriterioFuente criterio) {
    Flux<Hecho> hechoFlux;
    if (archivo != null) {
      hechoFlux = webClient
          .get()
          //.uri("/{idArchivo}/hechos", archivo.getId())
          .uri(uriBuilder -> uriBuilder
              .path("/{idArchivo}/hechos")
              .queryParamIfPresent("categoria", Optional.ofNullable(criterio.getCategoria()))
              .queryParamIfPresent("fechaDesde", Optional.ofNullable(criterio.getFechaDesde()))
              .queryParamIfPresent("fechaHasta", Optional.ofNullable(criterio.getFechaHasta()))
              .queryParamIfPresent("provincia", Optional.ofNullable(criterio.getProvincia()))
              .queryParamIfPresent("localidad", Optional.ofNullable(criterio.getLocalidad()))
              .build(archivo.getId()))
          .retrieve()
          .bodyToFlux(HechoInputDTO.class)
          .map(this.mapper::mapearHecho);
    } else {
      hechoFlux = webClient
          .get()
          .uri("/hechos")
          .retrieve()
          .bodyToFlux(HechoInputDTO.class)
          .map(this.mapper::mapearHecho);
    }

    List<Hecho> hechosImportados = hechoFlux.collectList().block();

    // seteo fuentes
    if (hechosImportados != null) {
      hechosImportados.forEach(h -> h.setFuente(fuenteEstatica));
    }

    return hechosImportados;

  }

  public List<Hecho> importarHechosRecientes(Fuente fuenteEstatica, LocalDateTime fechaAlta) {
    List<Hecho> hechosRecientesImportados;
    //var unaHora = 1;
    //LocalDateTime fechaAlta = LocalDateTime.now().minusHours(unaHora);

    hechosRecientesImportados = webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path("/hechos")
            .queryParam("fechaAlta", fechaAlta)
            .build())
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .map(this.mapper::mapearHecho)
        .collectList()
        .block();

    if (hechosRecientesImportados != null) {
      hechosRecientesImportados.forEach(hecho -> hecho.setFuente(fuenteEstatica));
    }
    return hechosRecientesImportados;
  }

  public void eliminarHecho(Hecho hecho) {
    Map<String, Object> body = new HashMap<>();
    body.put("estaEliminado", true);

    this.webClient.patch()
        .uri("/hechos/" + hecho.getId())
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue(body) // Como es un patch, veo mas optimo mandar el id y el estaEliminado en true de una
        .retrieve()
        .toBodilessEntity()
        .block();
  }

}
