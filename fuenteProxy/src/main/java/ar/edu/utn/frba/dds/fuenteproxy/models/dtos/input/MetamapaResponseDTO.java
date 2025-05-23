package ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import java.util.List;
import lombok.Data;

@Data
public class MetamapaResponseDTO {
  List<HechoOutputDTO> hechos;
}
