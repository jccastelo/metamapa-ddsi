package ar.edu.utn.frba.dds.fuentedinamica.models.dtos;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FiltroDto {
  private String categoria;
  private LocalDateTime fechaDesde;
  private LocalDateTime fechaHasta;
  private String provincia;
  private String localidad;
}
