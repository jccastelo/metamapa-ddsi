package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.dtos.input.ColeccionInputDTO;

import java.util.List;

import ar.edu.utn.frba.dds.vistas.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.vistas.services.internal.WebApiCallerService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class AgregadorApiService {
  private final WebClient webClient;
  private String urlAgregador;
  private final WebApiCallerService webApiCallerService;

  public AgregadorApiService(@Value("${url.servicioAgregador}") String urlAgregador,
                             WebApiCallerService webApiCallerService) {
    this.urlAgregador= urlAgregador;
    this.webClient = WebClient.builder().build();
    this.webApiCallerService = webApiCallerService;

  }

  public List<ColeccionInputDTO> obtenerColecciones() {
    return this.webClient.get()
        .uri(this.urlAgregador + "/colecciones")
        .retrieve()
        .bodyToFlux(ColeccionInputDTO.class)
        .collectList()
        .block();
  }

  public List<HechoInputDTO> obtenerHechosDeColeccion(String idColeccion) {
    return this.webClient.get()
        .uri(this.urlAgregador + "/" + idColeccion +"/hechos")
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .collectList()
        .block();
  }
}
