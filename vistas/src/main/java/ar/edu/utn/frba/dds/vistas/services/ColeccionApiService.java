package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.dtos.input.ColeccionInputDTO;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ColeccionApiService {
  private final WebClient webClient;
  private String urlAgregador;

  public ColeccionApiService(@Value("${url.servicioAgregador}") String urlAgregador) {
    this.urlAgregador= urlAgregador;
    this.webClient = WebClient.builder().build();
  }

 public List<ColeccionInputDTO> obtenerColecciones(){
    return this.webClient.get()
        .uri(this.urlAgregador + "/colecciones")
        .retrieve()
        .bodyToFlux(ColeccionInputDTO.class)
        .collectList()
        .block();
 }
}
