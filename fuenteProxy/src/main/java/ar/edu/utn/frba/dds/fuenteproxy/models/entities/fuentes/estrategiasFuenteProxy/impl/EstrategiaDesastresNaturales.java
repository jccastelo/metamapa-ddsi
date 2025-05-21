package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import java.util.List;
import lombok.Getter;

public class EstrategiaDesastresNaturales implements EstrategiaImportacionProxy {
  private String baseURLServicio;
  private String nombre;

  public EstrategiaDesastresNaturales(){
    this.baseURLServicio = "https://api-ddsi.disilab.ar/public";
    this.nombre = "desastres_naturales";
  }
  @Override
  public String getBaseUrl() {
    return this.baseURLServicio;
  }
  @Override
  public String getNombre() {
    return this.nombre;
  }
}
