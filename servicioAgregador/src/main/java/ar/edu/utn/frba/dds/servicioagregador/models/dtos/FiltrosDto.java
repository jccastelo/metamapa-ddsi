package ar.edu.utn.frba.dds.servicioagregador.models.dtos;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class FiltrosDto {
  private String categoria;
  private String provincia;
  private String localidad;
  private LocalDateTime fechaAcontecimientoDesde;
  private LocalDateTime fechaAcontecimientoHasta;
  private LocalDateTime fechaDeCargaDesde;
  private LocalDateTime fechaDeCargaHasta;
  private List<String> etiquetasId;
}
