package ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input;

import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContribuyenteDto;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class SolicitudDeModificacionInputDTO {
  private ContribuyenteDto solicitante;
  private String idHecho;
  private HechoInputDTO hechoModificado;
  private LocalDateTime fechaDeAlta;
}
