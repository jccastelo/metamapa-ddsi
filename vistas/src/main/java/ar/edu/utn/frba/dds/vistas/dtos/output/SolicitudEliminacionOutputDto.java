package ar.edu.utn.frba.dds.vistas.dtos.output;

import ar.edu.utn.frba.dds.vistas.dtos.ContribuyenteDto;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class SolicitudEliminacionOutputDto {
  private String id;
  private String hechoId;
  private ContribuyenteDto contribuyente;
  private String motivo;
  private LocalDateTime fechaAlta;
}
