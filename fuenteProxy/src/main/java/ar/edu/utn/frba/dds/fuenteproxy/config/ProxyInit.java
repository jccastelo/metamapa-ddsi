package ar.edu.utn.frba.dds.fuenteproxy.config;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaDesastresNaturales;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaMetamapa;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.impl.FuenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ProxyInit implements CommandLineRunner {

  @Autowired
  private FuenteRepository fuenteRepository;

  @Override
  public void run(String... args) {
    FuenteProxy fuenteDesastre = new FuenteProxy(new Proxy("desastres-api"),
        new EstrategiaDesastresNaturales(WebClient.builder().build()),
        "https://api-ddsi.disilab.ar/public");
    this.fuenteRepository.save(fuenteDesastre);

    FuenteProxy fuenteMetamapa = new FuenteProxy(new Proxy("metamapa"),
        new EstrategiaMetamapa(WebClient.builder().build()),
        "https://1906810b-764c-44e4-a887-b1daa0d7c9db.mock.pstmn.io");
    this.fuenteRepository.save(fuenteMetamapa);
  }
}

