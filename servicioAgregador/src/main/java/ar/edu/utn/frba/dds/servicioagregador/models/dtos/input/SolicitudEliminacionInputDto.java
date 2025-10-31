package ar.edu.utn.frba.dds.servicioagregador.models.dtos.input;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ContribuyenteDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SolicitudEliminacionInputDto {
  private String id;
  private String hechoId;
  private String hechoTitulo;
  private ContribuyenteDto contribuyente;
  private String motivo;
  private LocalDateTime fechaAlta;
}
