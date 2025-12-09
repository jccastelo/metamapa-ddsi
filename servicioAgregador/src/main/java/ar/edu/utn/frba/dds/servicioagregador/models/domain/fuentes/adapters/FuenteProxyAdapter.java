package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.CriterioFuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Proxy;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoProxyMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class FuenteProxyAdapter {
  private WebClient webClient;

  private String baseUrl;
  @Autowired
  private HechoProxyMapper mapper;

  public FuenteProxyAdapter(@Value("${url.fuente.proxy}") String baseUrl) {
    this.baseUrl = baseUrl;
    this.webClient = WebClient.create(this.baseUrl);
  }

  public List<Hecho> importarHechos(Proxy proxy, Fuente fuente, CriterioFuente criterio) {
    List<Hecho> hechos;
    hechos = webClient
        .get()
        .uri(uriBuilder -> uriBuilder
            .path("/{proxyId}/hechos")
            .queryParamIfPresent("categoria", Optional.ofNullable(criterio.getCategoria()))
            .queryParamIfPresent("fechaDesde", Optional.ofNullable(criterio.getFechaDesde()))
            .queryParamIfPresent("fechaHasta", Optional.ofNullable(criterio.getFechaHasta()))
            .queryParamIfPresent("provincia", Optional.ofNullable(criterio.getProvincia()))
            .queryParamIfPresent("localidad", Optional.ofNullable(criterio.getLocalidad()))
            .build(proxy.getId()))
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
    body.put("id", hecho.getId());
    body.put("titulo", hecho.getTitulo());
    body.put("estaEliminado", true);
    body.put("proxy", hecho.getProxy().getNombre());

    webClient.post()
        .uri("/hechosEliminados")
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue(body)
        .retrieve()
        .toBodilessEntity()
        .block();
  }
}
