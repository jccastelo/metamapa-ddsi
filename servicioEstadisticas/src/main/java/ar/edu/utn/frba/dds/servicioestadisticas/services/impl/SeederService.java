package ar.edu.utn.frba.dds.servicioestadisticas.services.impl;

import ar.edu.utn.frba.dds.servicioestadisticas.services.IEstadisticaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SeederService {
  @Autowired
  private IEstadisticaService estadisticaService;

  public void init() {
    this.estadisticaService.generasEstadisticasProvincia();
    this.estadisticaService.generarEstadisticasCategoria();
    this.estadisticaService.generarEstadisticasSpam();
  }
}
