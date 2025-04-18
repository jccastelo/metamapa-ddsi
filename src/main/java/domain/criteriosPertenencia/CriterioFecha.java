package domain.criteriosPertenencia;

import domain.Hecho;
import java.time.LocalDate;

public class CriterioFecha implements CriterioDePertenencia {
  private LocalDate fechaInicial;
  private LocalDate fechaFinal;

  @Override
  public Boolean cumpleCriterio(Hecho hecho) {
    return hecho.getFechaAcontecimiento().isAfter(this.fechaInicial)
        && hecho.getFechaAcontecimiento().isBefore(this.fechaFinal);
  }
}
