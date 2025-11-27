package ar.edu.utn.frba.dds.fuentedinamica.services.impl;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.HechoOutputDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ApiWebService {
  private WebClient webClient;

  private String agregadorUrl;

  public ApiWebService(@Value("${url.agregador}") String agregadorUrl) {
    this.agregadorUrl = agregadorUrl;
    this.webClient = WebClient.create(this.agregadorUrl);
  }

  public void editarHechoEnAgregador(HechoOutputDTO hechoDto) {

    String id = hechoDto.getId();

    this.webClient
        .put()
        .uri("/hechos/" + id)
        .bodyValue(hechoDto)
        .retrieve()
        .bodyToMono(Void.class)
        .block();
  }
}
