package ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.estrategiasFuenteEstatica;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "archivo")
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Archivo {
  @Id
  private String nombre;

  @Column(nullable = false, name = "tamanioEnBytes")
  private Integer tamanioEnBytes;
}
