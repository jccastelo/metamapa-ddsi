package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.services.apiServices.EstadisticaApiService;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class EstadisticaService {
  @Autowired
  private EstadisticaApiService estadisticaApiService;

  public ResponseEntity<byte[]> importarEstadisticasCategoria(LocalDateTime desde, LocalDateTime hasta){
    return this.estadisticaApiService.importarEstadisticasCategoria(desde, hasta);
  }
  public ResponseEntity<byte[]> importarEstadisticasProvincia(LocalDateTime desde, LocalDateTime hasta){
    return this.estadisticaApiService.importarEstadisticasProvincia(desde, hasta);
  }
  public ResponseEntity<byte[]> importarEstadisticasProvinciaCategoria(LocalDateTime desde, LocalDateTime hasta, String categoriaId){
    return this.estadisticaApiService.importarEstadisticasProvinciaCategoria(desde, hasta, categoriaId);
  }
  public ResponseEntity<byte[]> importarEstadisticasSpam(LocalDateTime desde, LocalDateTime hasta){
    return this.estadisticaApiService.importarEstadisticasSpam(desde, hasta);
  }
  public ResponseEntity<byte[]> importarEstadisticasHora(LocalDateTime desde, LocalDateTime hasta, String categoriaId){
    return this.estadisticaApiService.importarEstadisticasHora(desde, hasta, categoriaId);
  }

}
