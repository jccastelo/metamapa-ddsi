package ar.edu.utn.frba.dds.fuenteestatica.models.domain;

import lombok.Getter;

@Getter
public class Etiqueta {
  private String titulo;
  private String id;

  public Etiqueta(String titulo) {
    this.titulo = titulo;
  }
}
