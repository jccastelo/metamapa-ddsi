package ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.output;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SolicitudEliminacionOutputDto {
  private String id;
  private String hechoId;
  private String motivo;
  private LocalDateTime fechaAlta;
}
