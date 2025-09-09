package ar.edu.utn.frba.dds.servicioestadisticas.models.domain;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

//TODO -> TABLA ESTADISTICA_PROVINCIA O ALGO ASI
@NoArgsConstructor
@AllArgsConstructor

public class ResultadoProvincia {
  private Coleccion coleccion;
  private String provincia;
  private LocalDateTime timestamp;
}
