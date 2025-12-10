package ar.edu.utn.frba.dds.vistas.services.apiServices;

import ar.edu.utn.frba.dds.vistas.services.internal.WebApiCallerService;
import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class EstadisticaApiService {
  private final WebClient webClient;
  private String urlEstadisticas;
  private final WebApiCallerService webApiCallerService;

  public EstadisticaApiService(@Value("${url.servicioEstadisticas}") String urlEstadisticas,
                             WebApiCallerService webApiCallerService) {
    this.urlEstadisticas= urlEstadisticas;
    this.webClient = WebClient.builder().baseUrl(urlEstadisticas).build();
    this.webApiCallerService = webApiCallerService;
  }
  public ResponseEntity<byte[]> importarEstadisticasCategoria(LocalDateTime desde, LocalDateTime hasta){
    return webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path("/estadisticasCategoria")
            .queryParam("fechaInicial", desde)
            .queryParam("fechaFinal", hasta)
            .build())
        .retrieve()
        .toEntity(byte[].class)
        .block();
  }
  public ResponseEntity<byte[]> importarEstadisticasProvincia(LocalDateTime desde, LocalDateTime hasta){
    return webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path("/estadisticasProvincia")
            .queryParam("fechaInicial", desde)
            .queryParam("fechaFinal", hasta)
            .build())
        .retrieve()
        .toEntity(byte[].class)
        .block();
  }
  public ResponseEntity<byte[]> importarEstadisticasProvinciaCategoria(LocalDateTime desde, LocalDateTime hasta, String categoriaId){
    return webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path("/estadisticasProvinciaCategoria")
            .queryParam("fechaInicial", desde)
            .queryParam("fechaFinal", hasta)
            .queryParam("categoria", categoriaId)
            .build())
        .retrieve()
        .toEntity(byte[].class)
        .block();
  }
  public ResponseEntity<byte[]> importarEstadisticasSpam(LocalDateTime desde, LocalDateTime hasta){
    return webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path("/estadisticasSpam")
            .queryParam("fechaInicial", desde)
            .queryParam("fechaFinal", hasta)
            .build())
        .retrieve()
        .toEntity(byte[].class)
        .block();
  }
  public ResponseEntity<byte[]> importarEstadisticasHora(LocalDateTime desde, LocalDateTime hasta, String categoriaId){
    return webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path("/estadisticasHora")
            .queryParam("fechaInicial", desde)
            .queryParam("fechaFinal", hasta)
            .queryParam("categoria", categoriaId)
            .build())
        .retrieve()
        .toEntity(byte[].class)
        .block();
  }
}
