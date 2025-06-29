package ar.edu.utn.frba.dds.servicioagregador.models.dtos.criteriosDePertenencia;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CriterioFechaDTO extends CriterioPertenenciaDTO {
  private LocalDateTime fechaInicial;
  private LocalDateTime fechaFinal;
}
