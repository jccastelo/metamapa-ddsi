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
import org.hibernate.annotations.Cache;

import java.time.LocalDateTime;

@Entity
@Table(name = "estadistica_provincia_por_categoria")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ResultadoProvinciaPorCategoria {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @CsvBindByName
  private String id;

  @Column(name = "categoria")
  @CsvBindByName
  private String categoria;

  @Column(name = "provincia")
  @CsvBindByName
  private String provincia;

  @Column(name = "cantidad")
  @CsvBindByName
  private Long cantidad;

  @Column(name = "timestamp")
  @CsvBindByName
  private LocalDateTime timestamp;

  public ResultadoProvinciaPorCategoria(String categoria, String provincia, Long cantidad) {
    this.categoria = categoria;
    this.provincia = provincia;
    this.cantidad = cantidad;
    this.timestamp = LocalDateTime.now();
  }
}
