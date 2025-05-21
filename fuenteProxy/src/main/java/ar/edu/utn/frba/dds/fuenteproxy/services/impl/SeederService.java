package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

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
    Fuente fuenteDePuruebasDesastres = new FuenteProxy(estrategiaDesastres);

    this.repositorioDeFuentes.save(fuenteDePuruebasDesastres);
  }
}
