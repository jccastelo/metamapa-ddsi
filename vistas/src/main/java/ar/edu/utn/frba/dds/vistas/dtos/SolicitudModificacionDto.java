package ar.edu.utn.frba.dds.vistas.dtos;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SolicitudModificacionDto {
  private String id;
  private String idHecho;
  private HechoDto hechoModificado;
  private LocalDateTime fechaDeAlta;
  private ContribuyenteDto solicitante;
  private List<EstadoRevisionDto> estadosRevision;
}
