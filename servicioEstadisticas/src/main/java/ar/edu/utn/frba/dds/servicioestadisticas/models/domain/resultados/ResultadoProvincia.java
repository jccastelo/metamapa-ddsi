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
@Table(name = "estadistica_provincia")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ResultadoProvincia {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @CsvBindByName
  private String id;

  @Column(name = "coleccion_id")
  @CsvBindByName
  private String coleccionId;

  @Column(name = "provincia")
  @CsvBindByName
  private String provincia;

  @Column(name = "cantidad")
  @CsvBindByName
  private Long cantidad;

  @Column(name = "timestamp")
  @CsvBindByName
  private LocalDateTime timestamp;

  public ResultadoProvincia(String coleccionId, String provincia, Long cantidad) {
    this.coleccionId = coleccionId;
    this.provincia = provincia;
    this.cantidad = cantidad;
    this.timestamp = LocalDateTime.now();
  }
}
