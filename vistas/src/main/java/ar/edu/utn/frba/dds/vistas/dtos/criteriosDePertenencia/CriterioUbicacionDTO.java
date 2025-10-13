package ar.edu.utn.frba.dds.vistas.dtos.criteriosDePertenencia;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CriterioUbicacionDTO extends CriterioPertenenciaDTO {
  private String pais;
  private String provincia;
  private String localidad;
}
