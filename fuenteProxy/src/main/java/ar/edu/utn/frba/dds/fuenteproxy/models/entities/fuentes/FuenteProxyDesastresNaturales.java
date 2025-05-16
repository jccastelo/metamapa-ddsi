package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import java.util.List;

public class FuenteProxyDesastresNaturales implements Fuente{
  private String email;
  private String contrasenia;
  @Override
  public List<Hecho> importarHechos() {
    return null;
  }
}
