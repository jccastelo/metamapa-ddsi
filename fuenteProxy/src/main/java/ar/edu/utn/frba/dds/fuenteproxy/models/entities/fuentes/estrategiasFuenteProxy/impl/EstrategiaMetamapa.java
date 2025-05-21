package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import java.util.List;
import org.springframework.web.reactive.function.client.WebClient;

public class EstrategiaMetamapa implements EstrategiaImportacionProxy {
  private String baseURLServicio;
  private String nombre;

  public EstrategiaMetamapa(String url){
    this.baseURLServicio = url;
    this.nombre = "metamapa";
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
