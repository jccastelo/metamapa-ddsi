package ar.edu.utn.frba.dds.fuenteproxy;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Categoria;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
//@RestController
public class FuenteProxyApplication {

  public static void main(String[] args) {
    /*Categoria categoriaPrueba = new Categoria("Desastres");
    System.out.printf(categoriaPrueba.getNombre());*/
    SpringApplication.run(FuenteProxyApplication.class, args);
  }

}
