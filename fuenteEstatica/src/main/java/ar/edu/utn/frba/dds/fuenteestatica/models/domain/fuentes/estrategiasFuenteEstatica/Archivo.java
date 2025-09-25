package ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.estrategiasFuenteEstatica;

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
@Table(name = "archivo")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Archivo {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(nullable = false, name = "nombre")
  private String nombre;

  @Column(nullable = false, name = "tamanioEnBytes")
  private Integer tamanioEnBytes;

  public Archivo(String nombre, Integer tamanioEnBytes) {
    this.nombre = nombre;
    this.tamanioEnBytes = tamanioEnBytes;
  }
}
