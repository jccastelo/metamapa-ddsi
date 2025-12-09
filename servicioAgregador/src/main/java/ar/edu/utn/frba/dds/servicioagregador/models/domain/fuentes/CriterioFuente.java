package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class CriterioFuente {
  private String categoria;
  private LocalDateTime fechaDesde;
  private LocalDateTime fechaHasta;
  private String provincia;
  private String localidad;
}
