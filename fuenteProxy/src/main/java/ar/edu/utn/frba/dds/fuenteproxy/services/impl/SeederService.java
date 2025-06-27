package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.*;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuentesRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class SeederService {
  @Autowired
  private IFuentesRepository repositorioDeFuentes;
  @Autowired
  private IHechosRepository repositorioDeHechos;
  public void init(){
    WebClient webClient = WebClient.builder().build();

    EstrategiaImportacionProxy estrategiaDesastres = new EstrategiaDesastresNaturales(webClient);

    Fuente fuenteDePruebasDesastres = new FuenteProxy(estrategiaDesastres, "https://1906810b-764c-44e4-a887-b1daa0d7c9db.mock.pstmn.io");

    this.repositorioDeFuentes.save(fuenteDePruebasDesastres);

    EstrategiaImportacionProxy estrategiaMetamapa= new EstrategiaMetamapa(webClient);

    Fuente fuenteDePruebasMetamapa = new FuenteProxy(estrategiaMetamapa, "https://1906810b-764c-44e4-a887-b1daa0d7c9db.mock.pstmn.io");

    this.repositorioDeFuentes.save(fuenteDePruebasMetamapa);
  }
}
