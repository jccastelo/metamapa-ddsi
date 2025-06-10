package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoProxyMapper;
import lombok.Data;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Data
public class FuenteProxy implements Fuente {
  private String tipo;
  private String proxy;
  private final WebClient webClient;
  private HechoProxyMapper mapper;

  public FuenteProxy(String proxy, HechoProxyMapper mapper) {
    this.tipo = "proxy";
    this.proxy = proxy;
    this.webClient = WebClient.builder().baseUrl("localhost:8082/fuenteProxy").build();
    this.mapper = mapper;
  }

  @Override
  public List<Hecho> importarHechos() {
    return webClient
        .get()
        .uri("/{proxyId}/hechos", this.proxy)
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .map(hechoDto -> this.mapper.mapearHecho(hechoDto))
        .collectList()
        .block();
  }

  @Override
  public List<Hecho> importarHechosRecientes() {
    return List.of();
  }
}
