package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados;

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

import java.time.LocalDateTime;

@Entity
@Table(name = "estadistica_categoria")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ResultadoCategoria {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "categoria")
  private String categoria;

  @Column(name = "timestamp")
  private LocalDateTime timestamp;

  public ResultadoCategoria(String categoria) {
    this.categoria = categoria;
    this.timestamp = LocalDateTime.now();
  }
}