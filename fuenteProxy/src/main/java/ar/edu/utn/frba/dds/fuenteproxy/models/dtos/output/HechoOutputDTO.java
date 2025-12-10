package ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.IInputDTO;
import java.time.LocalDateTime;
import java.util.List;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.ProxyDto;
import lombok.Data;

@Data
public class HechoOutputDTO implements IInputDTO {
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
  private String archivoOrigen;
  private Boolean estaEliminado;
  private ProxyDto proxy;
}
