package ar.edu.utn.frba.dds.servicioagregador;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ServicioAgregadorApplication {

  @GetMapping("/servicioAgregador/HealthCheck")
  public String healthCheck() {
    return "OK";
  }

  public static void main(String[] args) {
    SpringApplication.run(ServicioAgregadorApplication.class, args);
  }

}
