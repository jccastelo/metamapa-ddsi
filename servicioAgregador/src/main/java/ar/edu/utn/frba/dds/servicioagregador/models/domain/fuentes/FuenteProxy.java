package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class FuenteProxy extends Fuente {
  private String proxy;

  public FuenteProxy(String proxy) {
    this.tipo = "proxy";
    this.proxy = proxy;
  }
}
