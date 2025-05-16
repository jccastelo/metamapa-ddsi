package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.DesastresNaturalesOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.DesastresNaturalesResponseDTO;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
@Service
public class DesastresNaturalesService {
  private WebClient webClient;
  private String autorizacion;
  public DesastresNaturalesService(WebClient.Builder webClientBuilder) {
    this.webClient = webClientBuilder.baseUrl("https://api-ddsi.disilab.ar/public").build();
  }

  public List<DesastresNaturalesOutputDTO> getAllHechos() {
    return webClient
        .get()
        .uri("/api/desastres")
        .retrieve()
        .bodyToMono(DesastresNaturalesResponseDTO.class)
        .map(DesastresNaturalesResponseDTO::getHechos).block();
  }

 public List<DesastresNaturalesOutputDTO> getHechosWithParams(Integer page, Integer per_page) {
    return webClient
        .get()
        .uri(uriBuilder -> uriBuilder
            .path("/api/desastres")
            .queryParam("page", page)
            .queryParam("per_page", per_page)
            .build())
        .retrieve()
        .bodyToMono(DesastresNaturalesResponseDTO.class)
        .map(DesastresNaturalesResponseDTO::getHechos).block();
  }

  public DesastresNaturalesOutputDTO getHechoById(Long id) {
    return webClient
        .get()
        .uri("/api/desastres/{id}", id)
        .retrieve()
        .bodyToMono(DesastresNaturalesOutputDTO.class).block();
  }
}
