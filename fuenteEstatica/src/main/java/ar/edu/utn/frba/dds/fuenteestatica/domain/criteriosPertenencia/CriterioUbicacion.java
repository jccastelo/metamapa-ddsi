package ar.edu.utn.frba.dds.fuenteestatica.domain.criteriosPertenencia;

import ar.edu.utn.frba.dds.fuenteestatica.domain.Hecho;
import ar.edu.utn.frba.dds.fuenteestatica.domain.ubicacion.Ubicacion;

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
