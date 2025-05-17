package ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class CriterioDePertenencia {
  private List<ICriterioDePertenencia> criterios;

  public CriterioDePertenencia() {
    this.criterios = new ArrayList<>();
  }

  public void agregarCriterio(ICriterioDePertenencia criterio) {
    this.criterios.add(criterio);
  }

  public Boolean cumpleCriterios(Hecho hecho) {
    return criterios
        .stream()
        .allMatch(criterio -> criterio.cumpleCriterio(hecho));
  }
}
