package ar.edu.utn.frba.dds.fuenteproxy.services.impl.apiService;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.IInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesResponseDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaDesastresNaturales;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuentesRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechosRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
@Service
public class DesastresNaturalesService implements IapiAConsumirService {
  @Autowired
  private IFuentesRepository repositorioDeFuentes;
  @Autowired
  private IHechosRepository repositorioDeHechos;
  @Autowired
  private WebClient.Builder webClientBuilder;
  @Override
  public List<HechoOutputDTO> getAllHechos(Fuente unaFuente) {
    WebClient webClient = obtenerWebClient(unaFuente);
    EstrategiaDesastresNaturales estrategia = (EstrategiaDesastresNaturales) unaFuente.getEstrategia();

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
          .header(HttpHeaders.AUTHORIZATION, estrategia.getAccessToken())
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

  @Override
  public List<HechoOutputDTO> getHechosPorPagina(Integer page, Integer per_page, Fuente unaFuente) {
    WebClient webClient = obtenerWebClient(unaFuente);
    EstrategiaDesastresNaturales estrategia = (EstrategiaDesastresNaturales) unaFuente.getEstrategia();

    return webClient
        .get()
        .uri(uriBuilder -> uriBuilder
            .path("/api/desastres")
            .queryParam("page", page)
            .queryParam("per_page", per_page)
            .build())
        .header(HttpHeaders.AUTHORIZATION, estrategia.getAccessToken())
        .retrieve()
        .bodyToMono(DesastresNaturalesResponseDTO.class)
        .map(response -> response.getData().stream()
            .map(this::hechoOutputDTO)
            .toList())
        .block();
  }
  public HechoOutputDTO getHechoById(Fuente unaFuente, Long id) {
    WebClient webClient = obtenerWebClient(unaFuente);
    EstrategiaDesastresNaturales estrategia = (EstrategiaDesastresNaturales) unaFuente.getEstrategia();

    return webClient
        .get()
        .uri("/api/desastres/{id}", id)
        .header(HttpHeaders.AUTHORIZATION, estrategia.getAccessToken())
        .retrieve()
        .bodyToMono(HechoOutputDTO.class).block();
  }

  @Override
  public WebClient obtenerWebClient(Fuente unaFuente) {
    return webClientBuilder.baseUrl(unaFuente.getEstrategia().getBaseUrl()).build();
  }

  public HechoOutputDTO hechoOutputDTO(IInputDTO inputOriginal){
    DesastresNaturalesInputDTO input = (DesastresNaturalesInputDTO) inputOriginal;
    HechoOutputDTO hechoDTO = new HechoOutputDTO();
    //todo Por ahora hecho output dto es igual al input de la api, falta darle el formato que queramos
    hechoDTO.setId(input.getId());
    hechoDTO.setTitulo(input.getTitulo());
    hechoDTO.setDescripcion(input.getDescripcion());
    return hechoDTO;
  }
}
