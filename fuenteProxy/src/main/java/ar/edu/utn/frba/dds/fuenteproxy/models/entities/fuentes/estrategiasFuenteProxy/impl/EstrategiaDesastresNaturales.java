package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.IInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.ProxyDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesResponseDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.headers.Authorization;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpHeaders;
import org.springframework.web.reactive.function.client.WebClient;
@Getter
@Setter
public class EstrategiaDesastresNaturales implements EstrategiaImportacionProxy {

  private final String accessTokenString;
  private WebClient webClient;
  public EstrategiaDesastresNaturales(WebClient webClient) {
    Properties props = new Properties();
    String ayuda;
    try {
      props.load(getClass().getClassLoader().getResourceAsStream("application.properties"));
      this.accessTokenString = props.getProperty("desastres_auto");
      ayuda = props.getProperty("desastres_url");
    } catch (IOException e) {
      throw new RuntimeException("No se pudo leer el archivo de configuración", e);
    }

    this.webClient = WebClient.builder()
        .baseUrl(ayuda)
        .defaultHeaders(headers -> headers.set(HttpHeaders.AUTHORIZATION, this.accessTokenString))
        .build();

    System.out.printf("Creando WebClient\n\n\n\n\n%s\n\n\n\n\n\n",this.accessTokenString);
  }
  @Override
  public HechoOutputDTO convertirAHecho(IInputDTO input) {
    DesastresNaturalesInputDTO inputOriginal = (DesastresNaturalesInputDTO) input;
    HechoOutputDTO hechoDTO = new HechoOutputDTO();
    hechoDTO.setId(inputOriginal.getId());
    hechoDTO.setTitulo(inputOriginal.getTitulo());
    hechoDTO.setDescripcion(inputOriginal.getDescripcion());
    hechoDTO.setCategoriasId(List.of(inputOriginal.getCategoria()));
    hechoDTO.setLatitud(inputOriginal.getLatitud());
    hechoDTO.setLongitud(inputOriginal.getLongitud());
    hechoDTO.setFechaAcontecimiento(inputOriginal.getFecha_hecho());
    hechoDTO.setFechaDeCarga(inputOriginal.getCreated_at());
    hechoDTO.setEstaEliminado(false);
    return hechoDTO;
  }
  @Override
  public List<HechoOutputDTO> obtenerHechosDeFuente(String urlServicio, Proxy proxy) {
    if(urlServicio == null) throw new NullPointerException("La url del servicio esta vacia");

    //WebClient webClient = WebClient.builder().baseUrl(urlServicio).build();
    System.out.printf("\n\n\n\n\n\n\n\n\n\n\nhola%sadios\n\n\n\n\n\n\n\n\n\n\n",urlServicio);
    AtomicInteger page = new AtomicInteger(1);
    Integer perPage = 100;

    List<HechoOutputDTO> listaCompleta = new ArrayList<>();
    List<HechoOutputDTO> listaDePagina;

    do {
      Integer paginaActual = page.get();
      listaDePagina = this.webClient
          .get()
          .uri(uriBuilder -> uriBuilder
              .path("/api/desastres")
              .queryParam("page", paginaActual)
              .queryParam("per_page", perPage)
              .build())
          .header(HttpHeaders.AUTHORIZATION, this.accessTokenString)
          .retrieve()
          .bodyToMono(DesastresNaturalesResponseDTO.class)
          .map(response -> response.getData().stream()
              .map(this::convertirAHecho)
              .toList())
          .block();

      if (listaDePagina != null) {
        listaDePagina.forEach(h -> h.setProxy(new ProxyDto(proxy.getId(), proxy.getNombre())));
        listaCompleta.addAll(listaDePagina);
        page.incrementAndGet();
      }
    } while (listaDePagina != null && !listaDePagina.isEmpty());
    return listaCompleta;
  }

  @Override
  public HechoOutputDTO obtenerHechoParticular(String url, String idHecho) {
    return this.webClient
        .get()
        .uri(uriBuilder -> uriBuilder
            .path("/api/desastres/{id}")
            .build(idHecho))
        .header(HttpHeaders.AUTHORIZATION, this.accessTokenString)
        .retrieve()
        .bodyToMono(DesastresNaturalesInputDTO.class)
        .map(this::convertirAHecho)
        .block();
  }
}
