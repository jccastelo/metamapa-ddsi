package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "archivo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Archivo {
  @Id
  private String id;

  @Column(name = "nombre")
  private String nombre;

  @Column(name = "tamanioEnBytes")
  private Integer tamanioEnBytes;

  public Archivo(String id, String nombre) {
    this.id = id;
    this.nombre = nombre;
  }
}
