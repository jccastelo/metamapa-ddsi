package ar.edu.utn.frba.dds.fuentedinamica.models.domain.contenidoMultimedia;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "contenidoMultimedia")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ContenidoMultimedia {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "path")
  private String path;

  @Column(name = "descripcion", columnDefinition = "Text")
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