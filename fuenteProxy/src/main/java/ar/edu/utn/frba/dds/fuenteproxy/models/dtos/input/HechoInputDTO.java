package ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class HechoInputDTO {
  private String id;
  private String titulo;
  private String descripcion;
  private List<String> categoriasId;
  private Double latitud;
  private Double longitud;
  private LocalDateTime fechaAcontecimiento;
  private LocalDateTime fechaDeCarga;
  private String origen;
  private List<String> etiquetasId;
  private String archivoOrigen;
  private Boolean estaEliminado;
}
