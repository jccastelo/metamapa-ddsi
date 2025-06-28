package ar.edu.utn.frba.dds.fuentedinamica.models.domain;

import lombok.Getter;

@Getter
public class Etiqueta {
  private String id;
  private String titulo;

  public Etiqueta(String titulo) {
    this.titulo = titulo;
  }
}
