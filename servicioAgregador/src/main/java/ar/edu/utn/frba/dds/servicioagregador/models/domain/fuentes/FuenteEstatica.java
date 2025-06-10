package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoEstaticoMapper;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Getter
@Setter
public class FuenteEstatica implements Fuente {
  private String tipo;
  private Archivo archivo;
  private final WebClient webClient;
  private HechoEstaticoMapper mapper;

  public FuenteEstatica(HechoEstaticoMapper mapper) {
    this.tipo = "estatica";
    this.webClient = WebClient.builder().baseUrl("localhost:8080/fuenteEstatica").build();
  }

  public FuenteEstatica(Archivo archivo, HechoEstaticoMapper mapper) {
    this.tipo = "estatica";
    this.archivo = archivo;
    this.webClient = WebClient.builder().baseUrl("localhost:8080/fuenteEstatica").build();
    this.mapper = mapper;
  }

  @Override
  public List<Hecho> importarHechos() {
    if (this.archivo != null) {
      return webClient
          .get()
          .uri("/{archivo}/hechos", this.archivo.getNombre())
          .retrieve()
          .bodyToFlux(HechoInputDTO.class)
          .map(hechoDto -> this.mapper.mapearHecho(hechoDto))
          .collectList()
          .block();
    } else {
      return webClient
          .get()
          .uri("/hechos")
          .retrieve()
          .bodyToFlux(HechoInputDTO.class)
          .map(hechoDto -> this.mapper.mapearHecho(hechoDto))
          .collectList()
          .block();
    }
  }

  @Override
  public List<Hecho> importarHechosRecientes() {
    LocalDateTime fechaAlta = LocalDateTime.now().minusHours(1);
    String fechaAltaStr = fechaAlta.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME); //año-mes-diaThora
    String path = "localhost:8080/fuenteEstatica/hechos";

    List<Hecho> hechos = webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path(path)
            .queryParam("fechaAlta", fechaAltaStr)
            .build())
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .map(hechoDto -> this.mapper.mapearHecho(hechoDto))
        .collectList()
        .block();
    return hechos;
  }
}
