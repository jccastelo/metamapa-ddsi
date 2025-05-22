package ar.edu.utn.frba.dds.servicioagregador.scheduler;

import ar.edu.utn.frba.dds.servicioagregador.services.IColeccionService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Component
public class RefrescoHechoScheduler {

  private static final Logger logger = LoggerFactory.getLogger(RefrescoHechoScheduler.class);
  private final IColeccionService coleccionService;

  public RefrescoHechoScheduler(IColeccionService coleccionService) {
    this.coleccionService = coleccionService;
  }

  @Scheduled(fixedRate = 3600000) //1 hora
  public void refrescarColeccion() {
    coleccionService.refrescarColecciones()
        .doOnSuccess(v -> logger.info("Refresco de Colecciones exitoso"))
        .doOnError((Throwable e) -> logger.error("Error en el refresco de colecciones: {}", e.getMessage()))
        .subscribe();
  }

}


