package ar.edu.utn.frba.dds.servicioagregador.models.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "etiqueta")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Etiqueta {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "titulo", nullable = false)
  private String titulo;

  public Etiqueta(String titulo) {
    this.titulo = titulo;
  }
}
