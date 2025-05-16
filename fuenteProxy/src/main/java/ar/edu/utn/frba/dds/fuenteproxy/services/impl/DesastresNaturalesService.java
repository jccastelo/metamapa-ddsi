package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.DesastresNaturalesOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.DesastresNaturalesResponseDTO;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
@Service
public class DesastresNaturalesService {
  private WebClient webClient;
  public DesastresNaturalesService(WebClient.Builder webClientBuilder) {
    this.webClient = webClientBuilder.baseUrl("https://api-ddsi.disilab.ar/public").build();
  }

  public List<DesastresNaturalesOutputDTO> getAllHechos() {
    AtomicInteger page = new AtomicInteger(1);
    Integer perPage = 100;

    List<DesastresNaturalesOutputDTO> listaCompleta = new ArrayList<>();
    List<DesastresNaturalesOutputDTO> listaDePagina;

    do {
      Integer paginaActual = page.get();
      listaDePagina = webClient
          .get()
          .uri(uriBuilder -> uriBuilder
              .path("/api/desastres")
              .queryParam("page", paginaActual)
              .queryParam("per_page", perPage)
              .build())
          .header(HttpHeaders.AUTHORIZATION, "Bearer rY3j0CD1b4hpJBNWwZvJkva2NhsGEukeS2pFQkjE2yMBmk6sdlGQ5ATQkpYo")
          .retrieve()
          .bodyToMono(DesastresNaturalesResponseDTO.class)
          .map(DesastresNaturalesResponseDTO::getData)
          .block();

      if (listaDePagina != null) {
        listaCompleta.addAll(listaDePagina);
        page.incrementAndGet();
      }
    } while (listaDePagina != null && !listaDePagina.isEmpty());

    return listaCompleta;
  }

 public List<DesastresNaturalesOutputDTO> getHechosWithParams(Integer page, Integer per_page) {
    return webClient
        .get()
        .uri(uriBuilder -> uriBuilder
            .path("/api/desastres")
            .queryParam("page", page)
            .queryParam("per_page", per_page)
            .build())
        .header(HttpHeaders.AUTHORIZATION, "Bearer rY3j0CD1b4hpJBNWwZvJkva2NhsGEukeS2pFQkjE2yMBmk6sdlGQ5ATQkpYo")
        .retrieve()
        .bodyToMono(DesastresNaturalesResponseDTO.class)
        .map(DesastresNaturalesResponseDTO::getData).block();
  }

  public DesastresNaturalesOutputDTO getHechoById(Long id) {
    return webClient
        .get()
        .uri("/api/desastres/{id}", id)
        .retrieve()
        .bodyToMono(DesastresNaturalesOutputDTO.class).block();
  }
}
