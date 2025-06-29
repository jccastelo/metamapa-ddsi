package ar.edu.utn.frba.dds.servicioagregador.models.dtos.output;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Administrador;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.AdministradorDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EstadoSolicitudOutputDto {
  private String estado;
  private AdministradorDto administrador;
  private LocalDateTime fechaDeRevision;
}
