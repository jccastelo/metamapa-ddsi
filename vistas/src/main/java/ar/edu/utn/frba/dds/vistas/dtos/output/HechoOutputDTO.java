package ar.edu.utn.frba.dds.vistas.dtos.output;

import ar.edu.utn.frba.dds.vistas.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.vistas.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.vistas.dtos.ContribuyenteDto;
import ar.edu.utn.frba.dds.vistas.dtos.ProxyDto;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Data
public class HechoOutputDTO {
  private String id;
  private String titulo;
  private String descripcion;
  private String categoria;
  private List<ContenidoMultimediaDto> contenidoMultimedia;
  private Double latitud;
  private Double longitud;
  private String provincia;
  private String localidad;
  private String calle;
  private Integer altura;
  private LocalDateTime fechaAcontecimiento;
  private LocalDateTime fechaDeCarga;
  private String origen;
  private ContribuyenteDto contribuyente;
  private List<String> etiquetasId;
  private ArchivoDto archivoOrigen;
  private Boolean estaEliminado;
  private ProxyDto proxy;
}
