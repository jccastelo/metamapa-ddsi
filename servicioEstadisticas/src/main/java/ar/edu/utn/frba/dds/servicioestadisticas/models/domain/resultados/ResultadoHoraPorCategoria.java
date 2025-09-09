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
@Table(name = "estadistica_hora_por_categoria")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ResultadoHoraPorCategoria {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "categoria")
  private String categoria;

  @Column(name = "hora")
  private Integer hora;

  @Column(name = "cantidad")
  private Long cantidad;

  @Column(name = "timestamp")
  private LocalDateTime timestamp;

  public ResultadoHoraPorCategoria(String categoria, Integer hora, Long cantidad, LocalDateTime timestamp) {
    this.categoria = categoria;
    this.hora = hora;
    this.cantidad = cantidad;
    this.timestamp = timestamp;
  }
}
