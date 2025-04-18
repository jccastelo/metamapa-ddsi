package domain.criteriosPertenencia;

import domain.Hecho;
import domain.ubicacion.Ubicacion;

public class CriterioUbicacion implements CriterioDePertenencia {
  private Ubicacion ubicacion;

  @Override
  public Boolean cumpleCriterio(Hecho hecho) {
    return hecho.getUbicacion().equals(this.ubicacion);
  }
}
