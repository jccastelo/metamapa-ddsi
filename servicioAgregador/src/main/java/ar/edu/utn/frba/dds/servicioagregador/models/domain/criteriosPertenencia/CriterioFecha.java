package ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.rangoFechas.RangoFechas;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
public class CriterioFecha implements ICriterioDePertenencia {
  private RangoFechas rangoFechas;

  public CriterioFecha(RangoFechas rangoFechas) {
    this.rangoFechas = rangoFechas;
  }

  public CriterioFecha(LocalDateTime fechaInicial, LocalDateTime fechaFinal) {
    this.rangoFechas = new RangoFechas(fechaInicial, fechaFinal);
  }

  @Override
  public Boolean cumpleCriterio(Hecho hecho) {
    return this.rangoFechas.estaEntre(hecho.getFechaAcontecimiento());
  }
}
