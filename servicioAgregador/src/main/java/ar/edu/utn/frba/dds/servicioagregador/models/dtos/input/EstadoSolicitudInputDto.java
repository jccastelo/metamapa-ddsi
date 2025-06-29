package ar.edu.utn.frba.dds.servicioagregador.models.dtos.input;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.AdministradorDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EstadoSolicitudInputDto {
  private String estado;
  private AdministradorDto administrador;
}
