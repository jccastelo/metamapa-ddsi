package ar.edu.utn.frba.dds.fuenteproxy.models.entities;

import lombok.Getter;

@Getter
public class Categoria {
  private String nombre;

  public Categoria(String nombre) {
    this.nombre = nombre;
  }
  public String getNombre(){return nombre;}
}
