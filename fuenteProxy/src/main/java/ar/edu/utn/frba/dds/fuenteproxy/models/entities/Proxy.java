package ar.edu.utn.frba.dds.fuenteproxy.models.entities;

import lombok.Getter;

@Getter
public class Proxy {
  String nombre;

  public Proxy(String nombre) {
    this.nombre = nombre;
  }
}
