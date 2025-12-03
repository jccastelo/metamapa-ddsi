package ar.edu.utn.frba.dds.servicioestadisticas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class ServicioEstadisticasApplication {

  public static void main(String[] args) {
    SpringApplication.run(ServicioEstadisticasApplication.class, args);
  }

}
