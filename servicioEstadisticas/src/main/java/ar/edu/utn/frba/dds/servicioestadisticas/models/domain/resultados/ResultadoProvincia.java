package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "estadistica_provincia")
@NoArgsConstructor
@AllArgsConstructor
public class ResultadoProvincia {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "coleccion_id")
  private String coleccionId;

  @Column(name = "provincia")
  private String provincia;

  @Column(name = "timestamp")
  private LocalDateTime timestamp;

  public ResultadoProvincia(String coleccionId, String provincia, LocalDateTime timestamp) {
    this.coleccionId = coleccionId;
    this.provincia = provincia;
    this.timestamp = timestamp;
  }
}
