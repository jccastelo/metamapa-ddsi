package ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input;

import lombok.Data;

@Data
public class SolicitudEliminacionInputDto {
  private String id;
  private String hechoId;
  private Boolean esSpam;
}
