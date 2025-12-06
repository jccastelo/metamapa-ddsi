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
}
