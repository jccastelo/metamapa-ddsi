package ar.edu.utn.frba.dds.fuenteproxy.models.dtos;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class HechoDto implements IInputDTO {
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
  private ProxyDto proxy;
}
