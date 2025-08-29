package ar.edu.utn.frba.dds.fuenteproxy.models.entities.criteriosPertenencia;


import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.ubicacion.Ubicacion;

public class CriterioUbicacion implements ICriterioDePertenencia {
  private Ubicacion ubicacion;

  public CriterioUbicacion(Ubicacion ubicacion) {
    this.ubicacion = ubicacion;
  }

  @Override
  public Boolean cumpleCriterio(Hecho hecho) {
    return hecho.getUbicacion().esIgualA(this.ubicacion);
  }
}
