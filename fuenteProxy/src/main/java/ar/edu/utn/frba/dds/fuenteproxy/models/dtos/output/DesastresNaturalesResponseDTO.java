package ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output;

import java.util.List;
import lombok.Data;

@Data
public class DesastresNaturalesResponseDTO {
  private List<DesastresNaturalesOutputDTO> hechos;
  private Integer page;
  private Integer per_page;
}
