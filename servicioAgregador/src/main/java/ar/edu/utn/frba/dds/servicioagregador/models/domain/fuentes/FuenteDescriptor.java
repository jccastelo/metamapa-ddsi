package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class FuenteDescriptor {
  private String tipo;
  private Long id;
}
