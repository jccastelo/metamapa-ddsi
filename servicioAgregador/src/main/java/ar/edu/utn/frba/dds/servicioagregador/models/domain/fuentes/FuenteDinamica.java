package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import lombok.Data;

@Data

public class FuenteDinamica extends Fuente {
  public FuenteDinamica() {
    this.tipo = "dinamica";
  }
}
