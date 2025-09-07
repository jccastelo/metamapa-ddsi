package ar.edu.utn.frba.dds.fuenteproxy.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@NoArgsConstructor
@Getter
public class Proxy {
  @Column(name = "hechoEliminado_proxy")
  String nombre;

  public Proxy(String nombre) {
    this.nombre = nombre;
  }
}
