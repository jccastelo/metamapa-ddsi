package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import java.util.List;
import lombok.Getter;
import org.springframework.web.reactive.function.client.WebClient;

public class EstrategiaDesastresNaturales implements EstrategiaImportacionProxy {
  private String baseURLServicio;
  private String accessToken;
  private String nombre;
  public EstrategiaDesastresNaturales(){
    this.baseURLServicio = "https://api-ddsi.disilab.ar/public";
    this.accessToken = "Bearer rY3j0CD1b4hpJBNWwZvJkva2NhsGEukeS2pFQkjE2yMBmk6sdlGQ5ATQkpYo";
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
  public String getAccessToken(){return this.accessToken;}
}
