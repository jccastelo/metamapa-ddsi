package ar.edu.utn.frba.dds.servicioestadisticas.models.dtos;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class FiltrosDto {
  private String categoria;
  private Double latitud;
  private Double longitud;
  private LocalDateTime fechaAcontecimientoDesde;
  private LocalDateTime fechaAcontecimientoHasta;
  private LocalDateTime fechaDeCargaDesde;
  private LocalDateTime fechaDeCargaHasta;
  private List<String> etiquetasId;
}
