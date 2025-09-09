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
@Table(name = "estadistica_spam")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ResultadoSpam {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @CsvBindByName
  private String id;

  @Column(name = "cantidad")
  @CsvBindByName
  private Integer cantidad;

  @Column(name = "timestamp")
  @CsvBindByName
  private LocalDateTime timestamp;

  public ResultadoSpam(Integer cantidad) {
    this.cantidad = cantidad;
    this.timestamp = LocalDateTime.now();
  }
}
