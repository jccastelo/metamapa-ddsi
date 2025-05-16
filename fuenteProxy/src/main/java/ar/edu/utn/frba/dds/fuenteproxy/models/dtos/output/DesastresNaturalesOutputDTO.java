package ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class DesastresNaturalesOutputDTO {
  private Long id;
  private String titulo;
  private String descripcion;
  private String categoria;
  private Long latitud;
  private Long longitud;
  private LocalDateTime fecha_hecho;
  private LocalDateTime created_at;
  private LocalDateTime updated_at;
}
