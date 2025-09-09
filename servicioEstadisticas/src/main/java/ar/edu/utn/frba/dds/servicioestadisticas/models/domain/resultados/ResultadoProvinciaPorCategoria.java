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
  private String id;

  @Column(name = "categoria")
  private String categoria;

  @Column(name = "provincia")
  private String provincia;

  @Column(name = "cantidad")
  private Long cantidad;

  @Column(name = "timestamp")
  private LocalDateTime timestamp;

  public ResultadoProvinciaPorCategoria(String categoria, String key, Long value, LocalDateTime now) {
  }
}
