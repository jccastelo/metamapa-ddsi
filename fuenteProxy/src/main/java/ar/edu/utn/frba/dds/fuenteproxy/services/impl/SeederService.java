package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.*;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuenteRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuenteproxy.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class SeederService {
  @Autowired
  private IFuenteRepository repositorioDeFuentes;
  @Autowired
  private IHechoRepository repositorioDeHechos;
  @Autowired
  private IHechoService hechoService;

  public void init(){
    WebClient webClient = WebClient.builder().build();

    EstrategiaImportacionProxy estrategiaDesastres = new EstrategiaDesastresNaturales(webClient);

    FuenteProxy fuenteDePruebasDesastres = new FuenteProxy(new Proxy("api-desastres"), estrategiaDesastres, "https://1906810b-764c-44e4-a887-b1daa0d7c9db.mock.pstmn.io");

    this.repositorioDeFuentes.save(fuenteDePruebasDesastres);

    EstrategiaImportacionProxy estrategiaMetamapa= new EstrategiaMetamapa(webClient);

    FuenteProxy fuenteDePruebasMetamapa = new FuenteProxy(new Proxy("api-desastres"), estrategiaMetamapa, "https://1906810b-764c-44e4-a887-b1daa0d7c9db.mock.pstmn.io");

    this.repositorioDeFuentes.save(fuenteDePruebasMetamapa);
  }

  public void init2() {
    Proxy desastresProxy = new Proxy("desastres-api");
    FuenteProxy fuenteDesastre = new FuenteProxy(desastresProxy,
        new EstrategiaDesastresNaturales(WebClient.builder().build()),
        "https://api-ddsi.disilab.ar/public");
    this.repositorioDeFuentes.save(fuenteDesastre);

    List<HechoOutputDTO> hechosDesastre = fuenteDesastre
        .getEstrategia()
        .obtenerHechosDeFuente(fuenteDesastre.getDireccionDeLaFuente(), desastresProxy);
    this.hechoService.guardarTodos(hechosDesastre, desastresProxy);

    FuenteProxy fuenteMetamapa = new FuenteProxy(new Proxy("metamapa"),
        new EstrategiaMetamapa(WebClient.builder().build()),
        "https://1906810b-764c-44e4-a887-b1daa0d7c9db.mock.pstmn.io");
    this.repositorioDeFuentes.save(fuenteMetamapa);
  }
}
