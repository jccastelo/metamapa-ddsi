package ar.edu.utn.frba.dds.vistas.dtos.criteriosDePertenencia;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CriterioFechaDTO extends CriterioPertenenciaDTO {
  private LocalDateTime fechaInicial;
  private LocalDateTime fechaFinal;
}
