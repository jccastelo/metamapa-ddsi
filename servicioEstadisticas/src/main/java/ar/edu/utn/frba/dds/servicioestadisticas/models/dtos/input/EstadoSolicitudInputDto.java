package ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input;

import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.AdministradorDto;
import lombok.Data;

@Data
public class EstadoSolicitudInputDto {
  private String estado;
  private AdministradorDto administrador;
}
