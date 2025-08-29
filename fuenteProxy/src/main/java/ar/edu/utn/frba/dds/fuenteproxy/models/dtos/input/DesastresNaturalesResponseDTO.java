package ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesInputDTO;
import java.util.List;
import lombok.Data;

@Data
public class DesastresNaturalesResponseDTO {
  private List<DesastresNaturalesInputDTO> data;

}
