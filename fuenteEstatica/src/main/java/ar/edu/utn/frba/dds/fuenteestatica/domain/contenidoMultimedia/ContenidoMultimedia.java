package ar.edu.utn.frba.dds.fuenteestatica.domain.contenidoMultimedia;

import lombok.Setter;

@Setter
public class ContenidoMultimedia {
  String path;
  String descripcion;
  TipoContenido tipoContenido;

  public ContenidoMultimedia(String descripcion) {
    this.path = "";
    this.descripcion = descripcion;
    this.tipoContenido = null;
  }
}