package ar.edu.utn.frba.dds.servicioagregador.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AdministradorDto {
  private String id;
  private String nombre;
  private String apellido;
}
