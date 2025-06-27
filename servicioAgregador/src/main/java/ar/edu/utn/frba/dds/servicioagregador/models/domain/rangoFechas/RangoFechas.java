package ar.edu.utn.frba.dds.servicioagregador.models.domain.rangoFechas;

import java.time.LocalDateTime;

public class RangoFechas {
  private LocalDateTime fechaInicial;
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