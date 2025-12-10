package ar.edu.utn.frba.dds.vistas.dtos.output;

import ar.edu.utn.frba.dds.vistas.dtos.AdministradorDto;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class EstadoSolicitudOutputDto {
  private String estado;
  private AdministradorDto administrador;
  private LocalDateTime fechaDeRevision;
}
