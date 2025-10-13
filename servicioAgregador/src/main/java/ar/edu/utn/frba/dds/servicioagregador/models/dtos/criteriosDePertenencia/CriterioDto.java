package ar.edu.utn.frba.dds.servicioagregador.models.dtos.criteriosDePertenencia;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CriterioDto {
  private String tipo;
  private LocalDateTime fechaInicial;
  private LocalDateTime fechaFinal;
  private String pais;
  private String provincia;
  private String localidad;
  private String categoria;
}
