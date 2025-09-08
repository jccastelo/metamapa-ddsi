package ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input;

import lombok.Data;

@Data
public class SolicitudEliminacionInputDto {
  private String hechoId;
  private String motivo;
}
