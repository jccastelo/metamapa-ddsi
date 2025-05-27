package ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.IInputDTO;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class HechoOutputDTO implements IInputDTO {
  private Long id;
  private String titulo;
  private String descripcion;
  private String categoria;
  private Long latitud;
  private Long longitud;
  private LocalDateTime fechaAcontecimiento;
  private LocalDateTime fechaDeCarga;
}
