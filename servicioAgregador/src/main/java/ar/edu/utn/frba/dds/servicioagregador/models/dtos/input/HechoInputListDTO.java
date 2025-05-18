package ar.edu.utn.frba.dds.servicioagregador.models.dtos.input;

import lombok.Data;
import java.util.List;

@Data
public class HechoInputListDTO {
  private List<HechoInputDTO> hechos;
}
