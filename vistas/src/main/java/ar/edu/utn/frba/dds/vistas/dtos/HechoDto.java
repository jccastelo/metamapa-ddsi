package ar.edu.utn.frba.dds.vistas.dtos;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;

@Data
public class HechoDto {
  private String id;
  private String titulo;
  private String descripcion;
  private String categoria;
  private List<ContenidoMultimediaDto> contenidoMultimedia = new ArrayList<>();
  private Double latitud;
  private Double longitud;
  private String provincia;
  private String localidad;
  private String calle;
  private Integer altura;
  @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
  private LocalDateTime fechaAcontecimiento;
  @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
  private LocalDateTime fechaDeCarga;
  private String origen;
  private ContribuyenteDto contribuyente;
  private List<String> etiquetasId;
  private ArchivoDto archivoOrigen;
  private Boolean estaEliminado;
  private ProxyDto proxy;

  public void agregarContenidoMultimedia(ContenidoMultimediaDto contenidoMultimedia) {
    this.contenidoMultimedia.add(contenidoMultimedia);
  }
}
