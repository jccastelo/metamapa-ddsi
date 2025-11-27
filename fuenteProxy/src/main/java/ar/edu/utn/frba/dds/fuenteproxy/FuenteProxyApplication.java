package ar.edu.utn.frba.dds.fuenteproxy;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Categoria;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@EnableCaching
@SpringBootApplication
public class FuenteProxyApplication {
  public static void main(String[] args) {
    SpringApplication.run(FuenteProxyApplication.class, args);
  }
}
