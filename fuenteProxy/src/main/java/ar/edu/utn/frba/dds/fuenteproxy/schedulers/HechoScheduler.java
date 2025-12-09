package ar.edu.utn.frba.dds.fuenteproxy.schedulers;

import ar.edu.utn.frba.dds.fuenteproxy.services.IHechoService;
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
