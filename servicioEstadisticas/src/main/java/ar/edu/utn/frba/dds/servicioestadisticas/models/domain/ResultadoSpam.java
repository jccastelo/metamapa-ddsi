package ar.edu.utn.frba.dds.servicioestadisticas.models.domain;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

//TODO -> TABLA ESTADISTICA_PROVINCIA O ALGO ASI
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ResultadoSpam {
  private Long cantidad;
  private LocalDateTime timestamp;
}
