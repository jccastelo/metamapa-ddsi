package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados;

import com.opencsv.bean.CsvBindByName;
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
  @CsvBindByName
  private String id;

  @Column(name = "categoria")
  @CsvBindByName
  private String categoria;

  @Column(name = "hora")
  @CsvBindByName
  private Integer hora;

  @Column(name = "cantidad")
  @CsvBindByName
  private Long cantidad;

  @Column(name = "timestamp")
  @CsvBindByName
  private LocalDateTime timestamp;

  public ResultadoHoraPorCategoria(String categoria, Integer hora, Long cantidad, LocalDateTime timestamp) {
    this.categoria = categoria;
    this.hora = hora;
    this.cantidad = cantidad;
    this.timestamp = timestamp;
  }
}
