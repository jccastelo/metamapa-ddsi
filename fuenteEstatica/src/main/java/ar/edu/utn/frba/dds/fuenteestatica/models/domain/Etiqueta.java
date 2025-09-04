package ar.edu.utn.frba.dds.fuenteestatica.models.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "etiqueta")
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Etiqueta {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(nullable = false, name = "titulo")
  private String titulo;


  public Etiqueta(String titulo) {
    this.titulo = titulo;
  }
}
