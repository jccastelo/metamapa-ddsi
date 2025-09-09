package ar.edu.utn.frba.dds.servicioestadisticas.schedulers;

import ar.edu.utn.frba.dds.servicioestadisticas.services.IEstadisticaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EstadisticasScheduler {

  @Autowired
  private IEstadisticaService estadisticaService;

  @Scheduled(fixedRate = 3600000) // 1 hora?
  public void generarEstadisticasProvincias() {
    this.estadisticaService.generasEstadisticasProvincia();
  }
}
