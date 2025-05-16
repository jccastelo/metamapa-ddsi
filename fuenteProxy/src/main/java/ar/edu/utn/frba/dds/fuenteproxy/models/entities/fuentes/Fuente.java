package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import java.util.List;


public interface Fuente {
  public List<Hecho> importarHechos();

}
