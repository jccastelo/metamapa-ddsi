package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.CriterioFuente;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoDinamicoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


@Component
public class FuenteDinamicaAdapter {
  private WebClient webClient;

  private String baseUrl;

  @Autowired
  private HechoDinamicoMapper mapper;

  public FuenteDinamicaAdapter(@Value("${url.fuente.dinamica}") String baseUrl) {
    this.baseUrl = baseUrl;
    this.webClient = WebClient.create(this.baseUrl);
  }

  public List<Hecho> importarHechos(Fuente fuenteDinamica, CriterioFuente criterio) {
    List<Hecho> hechos;
    hechos = webClient
        .get()
        .uri(uriBuilder -> uriBuilder
            .path("/hechos")
            .queryParamIfPresent("categoria", Optional.ofNullable(criterio.getCategoria()))
            .queryParamIfPresent("fechaDesde", Optional.ofNullable(criterio.getFechaDesde()))
            .queryParamIfPresent("fechaHasta", Optional.ofNullable(criterio.getFechaHasta()))
            .queryParamIfPresent("provincia", Optional.ofNullable(criterio.getProvincia()))
            .queryParamIfPresent("localidad", Optional.ofNullable(criterio.getLocalidad()))
            .build())
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .map(hechoDto -> this.mapper.mapearHecho(hechoDto))
        .collectList()
        .block();

    if (hechos != null) {
      hechos.forEach(hecho -> hecho.setFuente(fuenteDinamica));
    }
    return hechos;
  }

  public List<Hecho> importarHechosRecientes(Fuente fuente, LocalDateTime fechaAlta) {
    //var unaHora = 1;
    //LocalDateTime fechaAlta = LocalDateTime.now().minusHours(unaHora);
    List<Hecho> hechos;

    hechos = webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path("/hechos")
            .queryParam("fechaAlta", fechaAlta)
            .build())
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .map(hechoDto -> this.mapper.mapearHecho(hechoDto))
        .collectList()
        .block();

    if (hechos != null) {
      hechos.forEach(hecho -> hecho.setFuente(fuente));
    }
    return hechos;
  }

  public void eliminarHecho(Hecho hecho) {
    Map<String, Object> body = new HashMap<>();
    body.put("estaEliminado", true);

    webClient.patch()
        .uri("/hechos/" + hecho.getId())
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue(body) // Como es un patch, veo mas optimo mandar el id y el estaEliminado en true de una
        .retrieve()
        .toBodilessEntity()
        .block();
  }
}
