package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Archivo;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteEstatica;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoEstaticoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class FuenteEstaticaAdapter {
  private WebClient webClient;

  private String baseUrl;

  @Autowired
  private HechoEstaticoMapper mapper;

  public FuenteEstaticaAdapter(@Value("${url.fuente.estatica}") String baseUrl) {
    this.baseUrl = baseUrl;
    this.webClient = WebClient.create(this.baseUrl);
  }

  public List<Hecho> importarHechos(Archivo archivo, Fuente fuenteEstatica) {
    List<Hecho> hechosImportados;
    if (archivo != null) {
      hechosImportados = webClient
          .get()
          .uri("/{archivo}/hechos", archivo.getNombre())
          .retrieve()
          .bodyToFlux(HechoInputDTO.class)
          .map(hechoDto -> this.mapper.mapearHecho(hechoDto))
          .collectList()
          .block();
    } else {
      hechosImportados = webClient
          .get()
          .uri("/hechos")
          .retrieve()
          .bodyToFlux(HechoInputDTO.class)
          .map(hechoDto -> this.mapper.mapearHecho(hechoDto))
          .collectList()
          .block();
    }
    if (hechosImportados != null) {
      hechosImportados.forEach(hecho -> hecho.setFuente(fuenteEstatica));
    }
    return hechosImportados;
  }

  public List<Hecho> importarHechosRecientes(Fuente fuenteEstatica) {
    List<Hecho> hechosRecientesImportados;
    var unaHora = 1;
    LocalDateTime fechaAlta = LocalDateTime.now().minusHours(unaHora);
    String path = this.baseUrl + "/hechos";

    hechosRecientesImportados = webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path(path)
            .queryParam("fechaAlta", fechaAlta)
            .build())
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .map(hechoDto -> this.mapper.mapearHecho(hechoDto))
        .collectList()
        .block();

    if (hechosRecientesImportados != null) {
      hechosRecientesImportados.forEach(hecho -> hecho.setFuente(fuenteEstatica));
    }
    return hechosRecientesImportados;
  }

  public void eliminarHecho(Hecho hecho) {
    Map<String, Object> body = new HashMap<>();
    body.put("estaEliminado", true);

    this.webClient.patch()
        .uri("/hechos/" + hecho.getId())
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue(body) // Como es un patch, veo mas optimo mandar el id y el estaEliminado en true de una
        .retrieve()
        .toBodilessEntity()
        .block();
  }

}
