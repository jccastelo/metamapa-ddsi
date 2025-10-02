package ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.rangoFechas.RangoFechas;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@DiscriminatorValue("fecha")
@NoArgsConstructor
@Setter
@Getter
public class CriterioFecha extends ICriterioDePertenencia {

  @Embedded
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
