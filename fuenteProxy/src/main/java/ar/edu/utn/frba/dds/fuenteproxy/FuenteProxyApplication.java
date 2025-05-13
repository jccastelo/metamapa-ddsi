package ar.edu.utn.frba.dds.fuenteproxy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class FuenteProxyApplication {

  @GetMapping("/fuenteProxy/HealthCheck")
  public String healthCheck() {
    return "OK";
  }

  public static void main(String[] args) {
    SpringApplication.run(FuenteProxyApplication.class, args);
  }

}
