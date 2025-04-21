package domain.criteriosPertenencia;

import domain.Hecho;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class CriterioCompuesto implements CriterioDePertenencia {
  private List<CriterioDePertenencia> criterios;

  public CriterioCompuesto() {
    this.criterios = new ArrayList<>();
  }

  public void agregarCriterio(CriterioDePertenencia criterio) {
    this.criterios.add(criterio);
  }

  @Override
  public Boolean cumpleCriterio(Hecho hecho) {
    return criterios
        .stream()
        .allMatch(criterio -> criterio.cumpleCriterio(hecho));
  }
}
