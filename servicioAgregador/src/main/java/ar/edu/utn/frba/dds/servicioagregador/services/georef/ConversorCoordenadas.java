package ar.edu.utn.frba.dds.servicioagregador.services.georef;

import ar.edu.utn.frba.dds.servicioagregador.services.georef.request.Coordenada;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.request.CoordenadasRequest;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.response.Ubicacion;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.response.UbicacionResponse;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.response.UbicacionesResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Component
public class ConversorCoordenadas {

  private WebClient webClient;
  private String baseUrl;

  public ConversorCoordenadas(@Value("${url.georef}") String baseUrl) {
    this.baseUrl = baseUrl;
    this.webClient = WebClient.create(this.baseUrl);
  }

  public Mono<String> cordToProvincia(Double lat, Double lon) {
    return this.webClient
        .get()
        .uri(uriBuilder -> uriBuilder
          .path("/ubicacion")
          .queryParam("lat", lat)
          .queryParam("lon", lon)
          .build()
        )
        .retrieve()
        .bodyToMono(UbicacionResponse.class)
        .flatMap(resp -> {
          if (resp == null || resp.getUbicacion() == null || resp.getUbicacion().getProvincia() == null) {
            return Mono.empty();
          }
          return Mono.justOrEmpty(resp.getUbicacion().getProvincia().getNombre());
        });
  }

  public Mono<List<String>> coordsToProvincias(List<Coordenada> coords) {

    List<List<Coordenada>> tandas = new ArrayList<>();
    for (int i = 0; i < coords.size(); i += 1000) {
      tandas.add(coords.subList(i, Math.min(i + 1000, coords.size())));
    }

    return Flux.fromIterable(tandas)
        .flatMap(tanda -> {
          CoordenadasRequest request = new CoordenadasRequest(tanda);
          return webClient.post()
              .uri("/ubicacion")
              .bodyValue(request)
              .retrieve()
              .bodyToMono(UbicacionesResponse.class)
              .map(resp -> resp.getResultados().stream()
                  .map(res -> {
                    Ubicacion u = res.getUbicacion();
                    return (u != null && u.getProvincia() != null) ? u.getProvincia().getNombre() : null;
                  })
                  .filter(Objects::nonNull)
                  .toList()
              );
        })
        .flatMapIterable(list -> list)
        .collectList();
  }
}
