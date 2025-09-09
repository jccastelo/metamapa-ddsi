package ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.output;

import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.AdministradorDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EstadoSolicitudOutputDto {
  private String estado;
  private AdministradorDto administrador;
  private LocalDateTime fechaDeRevision;
}
