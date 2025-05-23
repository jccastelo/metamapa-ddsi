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

@Service
public class SeederService {
  @Autowired
  private IFuentesRepository repositorioDeFuentes;
  @Autowired
  private IHechosRepository repositorioDeHechos;

  public void init(){
    EstrategiaImportacionProxy estrategiaDesastres = new EstrategiaDesastresNaturales();
    Fuente fuenteDePruebasDesastres = new FuenteProxy(estrategiaDesastres);
    Hecho nuevoHecho1 = new Hecho("El alumno logro hacer un controller fachero");
    Hecho nuevoHecho2 = new Hecho("El alumno logro hacer un service algo prolijo");
    Hecho nuevoHecho3 = new Hecho("Hoy voy a cenar unas ricas milas de carne, emoji hot");
    this.repositorioDeFuentes.save(fuenteDePruebasDesastres);
    this.repositorioDeHechos.save(nuevoHecho1);
    this.repositorioDeHechos.save(nuevoHecho2);
    this.repositorioDeHechos.save(nuevoHecho3);
    EstrategiaImportacionProxy estrategiaMetamapa= new EstrategiaMetamapa("http://localhost:8082/servicioFuenteProxy");
    Fuente fuenteDePruebasMetamapa = new FuenteProxy(estrategiaMetamapa);
    this.repositorioDeFuentes.save(fuenteDePruebasMetamapa);
  }
}
