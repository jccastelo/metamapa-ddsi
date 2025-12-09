package ar.edu.utn.frba.dds.fuenteestatica.models.dtos.output;

import java.time.LocalDateTime;
import java.util.List;

import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.ArchivoDto;
import lombok.Data;

@Data
public class HechoOutputDTO {
  private String id;
  private String titulo;
  private String descripcion;
  private String categoria;
  private Double latitud;
  private Double longitud;
  private String provincia;
  private String localidad;
  private LocalDateTime fechaAcontecimiento;
  private LocalDateTime fechaDeCarga;
  private String origen;
  private List<String> etiquetasId;
  private ArchivoDto archivoOrigen;
  private Boolean estaEliminado;
}
