package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesResponseDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuentesRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechosRepository;
import ar.edu.utn.frba.dds.fuenteproxy.services.IapiAConsumirService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
@Service
public class DesastresNaturalesService implements IapiAConsumirService {
  @Autowired
  private IFuentesRepository repositorioDeFuentes;
  @Autowired
  private IHechosRepository repositorioDeHechos;
  private String accessToken;
  private WebClient webClient;
  public DesastresNaturalesService(WebClient.Builder webClientBuilder) {
    this.webClient = webClientBuilder.baseUrl("https://api-ddsi.disilab.ar/public").build();
    this.accessToken = "Bearer rY3j0CD1b4hpJBNWwZvJkva2NhsGEukeS2pFQkjE2yMBmk6sdlGQ5ATQkpYo";
  }
  @Override
  public List<HechoOutputDTO> getAllHechos() {
    AtomicInteger page = new AtomicInteger(1);
    Integer perPage = 100;

    List<HechoOutputDTO> listaCompleta = new ArrayList<>();
    List<HechoOutputDTO> listaDePagina;

    do {
      Integer paginaActual = page.get();
      listaDePagina = webClient
          .get()
          .uri(uriBuilder -> uriBuilder
              .path("/api/desastres")
              .queryParam("page", paginaActual)
              .queryParam("per_page", perPage)
              .build())
          .header(HttpHeaders.AUTHORIZATION, accessToken)
          .retrieve()
          .bodyToMono(DesastresNaturalesResponseDTO.class)
          .map(response -> response.getData().stream()
              .map(this::hechoOutputDTO)
              .toList())
          .block();

      if (listaDePagina != null) {
        listaCompleta.addAll(listaDePagina);
        page.incrementAndGet();
      }
    } while (listaDePagina != null && !listaDePagina.isEmpty());
    return listaCompleta;
  }

 public List<HechoOutputDTO> getHechosPorPagina(Integer page, Integer per_page) {
    return webClient
        .get()
        .uri(uriBuilder -> uriBuilder
            .path("/api/desastres")
            .queryParam("page", page)
            .queryParam("per_page", per_page)
            .build())
        .header(HttpHeaders.AUTHORIZATION, accessToken)
        .retrieve()
        .bodyToMono(DesastresNaturalesResponseDTO.class)
        .map(response -> response.getData().stream()
            .map(this::hechoOutputDTO)
            .toList())
        .block();
  }
  public HechoOutputDTO getHechoById(Long id) {
    //todo, esta tal cual en el ejemplo, falta desarrollar
    return webClient
        .get()
        .uri("/api/desastres/{id}", id)
        .retrieve()
        .bodyToMono(HechoOutputDTO.class).block();
  }
  public HechoOutputDTO hechoOutputDTO(DesastresNaturalesInputDTO input){
    HechoOutputDTO hechoDTO = new HechoOutputDTO();
    //todo Por ahora hecho output dto es igual al input de la api, falta darle el formato que queramos
    hechoDTO.setId(input.getId());
    hechoDTO.setTitulo(input.getTitulo());
    hechoDTO.setDescripcion(input.getDescripcion());
    return hechoDTO;
  }
}
