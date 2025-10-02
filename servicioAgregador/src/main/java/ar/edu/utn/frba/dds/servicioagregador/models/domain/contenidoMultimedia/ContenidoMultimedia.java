package ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name = "contenidoMultimedia")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContenidoMultimedia {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "path", nullable = false)
  private String path;

  @Column(name = "descripcion", columnDefinition = "text")
  private String descripcion;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipoContenido")
  private TipoContenido tipoContenido;

  public ContenidoMultimedia(String descripcion) {
    this.path = "";
    this.descripcion = descripcion;
    this.tipoContenido = null;
  }
}