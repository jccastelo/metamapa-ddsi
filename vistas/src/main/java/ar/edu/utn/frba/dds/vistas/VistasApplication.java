package ar.edu.utn.frba.dds.vistas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class VistasApplication {

  public static void main(String[] args) {
    SpringApplication.run(VistasApplication.class, args);
  }

}
