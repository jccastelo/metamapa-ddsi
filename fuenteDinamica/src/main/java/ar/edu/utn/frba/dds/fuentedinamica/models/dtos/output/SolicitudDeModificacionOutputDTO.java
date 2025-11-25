package ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output;

import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContribuyenteDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.EstadoRevisionDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input.HechoInputDTO;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SolicitudDeModificacionOutputDTO {
  private String id;
  private String idHecho;
  private HechoOutputDTO hechoModificado;
  private LocalDateTime fechaDeAlta;
  private List<EstadoRevisionDto> estadosRevision;
  private ContribuyenteDto solicitante;
  //private List<HechoOutputDTO> historialModificados;
}
