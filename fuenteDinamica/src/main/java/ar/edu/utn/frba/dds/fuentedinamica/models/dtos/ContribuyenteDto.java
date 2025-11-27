package ar.edu.utn.frba.dds.fuentedinamica.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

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
