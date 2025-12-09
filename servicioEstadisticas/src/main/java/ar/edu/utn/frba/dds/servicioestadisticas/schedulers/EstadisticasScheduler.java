package ar.edu.utn.frba.dds.servicioestadisticas.schedulers;

import ar.edu.utn.frba.dds.servicioestadisticas.services.IEstadisticaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EstadisticasScheduler {

  @Autowired
  private IEstadisticaService estadisticaService;

  @Scheduled(fixedRate = 3600000 * 24, initialDelay = 3600000 * 24) // 24 horas
  public void generarEstadisticas() {
    this.estadisticaService.generasEstadisticasProvincia();
    this.estadisticaService.generarEstadisticasCategoria();
    this.estadisticaService.generarEstadisticasProvinciaParaTodasLasCategorias();
    this.estadisticaService.generarEstadisticasHoraParaTodasLasCategorias();
    this.estadisticaService.generarEstadisticasSpam();
    System.out.println("TERMINE DE GENERAR LAS STATS");
  }
}
