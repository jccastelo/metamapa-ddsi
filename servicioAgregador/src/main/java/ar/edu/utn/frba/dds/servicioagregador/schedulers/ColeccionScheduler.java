package ar.edu.utn.frba.dds.servicioagregador.schedulers;

import ar.edu.utn.frba.dds.servicioagregador.services.IColeccionService;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ColeccionScheduler {
  private static final Logger logger = LoggerFactory.getLogger(ColeccionScheduler.class);
  private final IColeccionService coleccionService;

  public ColeccionScheduler(IColeccionService coleccionService) {
    this.coleccionService = coleccionService;
  }

  @Scheduled(fixedRate = 60000) //1 minuto
  public void refrescarColeccion() {
    System.out.println("Iniciando refrescar coleccion...");
    coleccionService.refrescarColecciones()
        .doOnSuccess(v -> logger.info("Refresco de Colecciones exitoso"))
        .doOnError((Throwable e) -> logger.error("Error en el refresco de colecciones: {}", e.getMessage()))
        .subscribe();
    System.out.println("Refresco de Colecciones exitoso");
  }

  //@Scheduled(cron = "${cron.consensuado}", zone = "${zona.consensuado}")
  @Scheduled(fixedRate = 60000) //1 minuto
  public void consensuarColecciones() {
    //var ayer = LocalDateTime.now().minusDays(1);
    System.out.println("Iniciando consensuar colecciones...");
    var haceUnMinuto = LocalDateTime.now().minusMinutes(1);
    this.coleccionService.consensuarColecciones(haceUnMinuto);
    System.out.println("Consensuado de Colecciones exitoso");
  }
}


