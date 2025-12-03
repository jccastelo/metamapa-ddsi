package ar.edu.utn.frba.dds.servicioagregador.schedulers;

import ar.edu.utn.frba.dds.servicioagregador.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class HechoScheduler {

  @Autowired
  private IHechoService hechoService;

  @Scheduled(cron = "${cron.provincias}", zone = "${zona.provincias}")
  public void agregarProvincias() {
    this.hechoService.completarUbicaciones();
  }
}
