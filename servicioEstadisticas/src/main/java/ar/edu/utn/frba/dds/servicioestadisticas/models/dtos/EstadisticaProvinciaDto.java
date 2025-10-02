package ar.edu.utn.frba.dds.servicioestadisticas.models.dtos;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EstadisticaProvinciaDto {
  private String id;
  private String coleccionId;
  private String provincia;
  private LocalDateTime timestamp;
}
