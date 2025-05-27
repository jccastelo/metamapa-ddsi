package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
public class FuenteEstatica extends Fuente {
  private Archivo archivo;

  public FuenteEstatica() {
    this.tipo = "estatica";
  }

  public FuenteEstatica(Archivo archivo) {
    this.tipo = "estatica";
    this.archivo = archivo;
  }
}
