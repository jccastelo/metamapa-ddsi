package ar.edu.utn.frba.dds.fuenteestatica.models.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@NoArgsConstructor
@Getter
public class Categoria {

  @Column(nullable = false, name = "categoria")
  private String nombre;

  public Categoria(String nombre) {
    this.nombre = nombre;
  }
}
