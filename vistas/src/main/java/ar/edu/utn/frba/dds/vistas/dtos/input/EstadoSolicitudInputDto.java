package ar.edu.utn.frba.dds.vistas.dtos.input;

import ar.edu.utn.frba.dds.vistas.dtos.AdministradorDto;
import lombok.Data;

@Data
public class EstadoSolicitudInputDto {
  private String estado;
  private AdministradorDto administrador;
}
