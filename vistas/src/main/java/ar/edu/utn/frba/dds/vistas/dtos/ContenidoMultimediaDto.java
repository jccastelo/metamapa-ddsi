package ar.edu.utn.frba.dds.vistas.dtos;

import lombok.Data;

@Data
public class ContenidoMultimediaDto {
  private String id;
  private String path;
  private String descripcion;
  private String tipoContenido;
  private Boolean eliminado = false;
}
