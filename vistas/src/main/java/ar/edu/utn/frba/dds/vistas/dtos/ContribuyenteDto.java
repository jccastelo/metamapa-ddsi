package ar.edu.utn.frba.dds.vistas.dtos;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContribuyenteDto {
  private String id;
  private String nombre;
  private String apellido;
  private LocalDate fechaDeNacimiento;
  private Boolean estaRegistrado;
}
