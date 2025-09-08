package ar.edu.utn.frba.dds.servicioagregador.models.domain.rangoFechas;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Embeddable
@NoArgsConstructor
@Getter
public class RangoFechas {
  @Column(name = "fechaInicial")
  private LocalDateTime fechaInicial;
  @Column(name = "fechaFinal")
  private LocalDateTime fechaFinal;


  public RangoFechas(LocalDateTime fechaInicial,  LocalDateTime fechaFinal) {
    this.fechaInicial = fechaInicial;
    this.fechaFinal = fechaFinal;
  }

  public boolean estaEntre(LocalDateTime fecha) {
    return fecha.isAfter(this.fechaInicial)
        && fecha.isBefore(this.fechaFinal);
  }

}