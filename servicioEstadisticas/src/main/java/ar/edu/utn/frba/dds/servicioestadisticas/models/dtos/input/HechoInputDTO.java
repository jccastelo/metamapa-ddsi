package ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input;

import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.ArchivoDto;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class HechoInputDTO {
  private String id;
  private String titulo;
  private String descripcion;
  private String categoria;
  private Double latitud;
  private Double longitud;
  private String provincia;
  private String localidad;
  private String calle;
  private Integer altura;
  private LocalDateTime fechaAcontecimiento;
  private LocalDateTime fechaDeCarga;
  private String origen;
  private List<String> etiquetasId;
  private Boolean estaEliminado;
}
