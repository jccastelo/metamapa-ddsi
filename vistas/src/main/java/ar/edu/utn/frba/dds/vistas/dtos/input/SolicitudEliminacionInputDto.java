package ar.edu.utn.frba.dds.vistas.dtos.input;

import ar.edu.utn.frba.dds.vistas.dtos.ContribuyenteDto;
import lombok.Data;

@Data
public class SolicitudEliminacionInputDto {
  private String hechoId;
  private ContribuyenteDto contribuyente;
  private String motivo;
}
