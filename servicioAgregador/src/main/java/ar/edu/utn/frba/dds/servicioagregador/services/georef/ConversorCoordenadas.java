package ar.edu.utn.frba.dds.servicioagregador.services.georef;

import ar.edu.utn.frba.dds.servicioagregador.services.georef.response.UbicacionResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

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
}
