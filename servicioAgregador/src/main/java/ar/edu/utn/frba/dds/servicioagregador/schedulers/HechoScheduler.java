package ar.edu.utn.frba.dds.servicioagregador.schedulers;

import ar.edu.utn.frba.dds.servicioagregador.services.IHechoService;
import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Getter
public class HechoScheduler {
  private static final Logger logger = LoggerFactory.getLogger(HechoScheduler.class);

  @Autowired
  private IHechoService hechoService;

  @Value("${cron.provincias}")
  private String cronProvincias;

  @Value("${zona.provincias}")
  private String zonaProvincias;

  @Scheduled(cron = "#{@hechoScheduler.cronProvincias}", zone = "#{@hechoScheduler.zonaProvincias}")
  public void agregarProvincias() {
    this.hechoService.completarUbicaciones();
  }
}
