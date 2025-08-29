package ar.edu.utn.frba.dds.servicioagregador.schedulers;

import ar.edu.utn.frba.dds.servicioagregador.services.IColeccionService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

@Getter
@Component
public class ColeccionScheduler {
  private static final Logger logger = LoggerFactory.getLogger(ColeccionScheduler.class);
  private final IColeccionService coleccionService;
  @Value("${cron.consensuado}")
  private String cronConsensuado;
  @Value("${zona.consensuado}")
  private String zonaConsensuado;

  public ColeccionScheduler(IColeccionService coleccionService) {
    this.coleccionService = coleccionService;
  }

  @Scheduled(fixedRate = 3600000) //1 hora
  public void refrescarColeccion() {
    coleccionService.refrescarColecciones()
        .doOnSuccess(v -> logger.info("Refresco de Colecciones exitoso"))
        .doOnError((Throwable e) -> logger.error("Error en el refresco de colecciones: {}", e.getMessage()))
        .subscribe();
  }

  @Scheduled(cron = "#{@coleccionScheduler.cronConsensuado}", zone = "#{@coleccionScheduler.zonaConsensuado}")
  public void consensuarColecciones() {
    var ayer = LocalDateTime.now().minusDays(1);
    this.coleccionService.consensuarColecciones(ayer);
  }
}


