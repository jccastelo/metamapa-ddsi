package domain.criteriosPertenencia;

import domain.Hecho;
import java.util.List;

public class CriterioCompuesto implements CriterioDePertenencia {
  private List<CriterioDePertenencia> criterios;

  @Override
  public Boolean cumpleCriterio(Hecho hecho) {
    return criterios
        .stream()
        .allMatch(criterio -> criterio.cumpleCriterio(hecho));
  }
}
