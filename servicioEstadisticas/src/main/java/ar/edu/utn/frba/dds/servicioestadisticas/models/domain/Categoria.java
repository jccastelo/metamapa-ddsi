package ar.edu.utn.frba.dds.servicioestadisticas.models.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Categoria {
  private String id;
  private String nombre;

  public Categoria(String nombre) {
    this.nombre = nombre;
  }
}
