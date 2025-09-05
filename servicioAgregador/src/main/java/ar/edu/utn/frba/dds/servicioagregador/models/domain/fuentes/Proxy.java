package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import lombok.Getter;

@Getter
public class Proxy {
  String id;
  String nombre;

  public Proxy(String nombre) {
    this.nombre = nombre;
  }
}
