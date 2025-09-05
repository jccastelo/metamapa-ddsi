package ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Administrador;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "estadoRevision")
@AllArgsConstructor
@Getter
public class EstadoRevision {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Enumerated(EnumType.STRING)
  @Column(name = "posibleEstado")
  private PosibleEstado estadoRevision;

  @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.MERGE)
  @JoinColumn(name = "administrador_id")
  private Administrador quienReviso;

  @Column(name = "fechaDeRevision")
  private LocalDateTime fechaDeRevision;

  @Column(name = "comentarioSugerencia", nullable = true, columnDefinition = "Text")
  private String comentarioSugerencia;

  public EstadoRevision() {
    this.estadoRevision = PosibleEstado.PENDIENTE;
  }

  public EstadoRevision(PosibleEstado estadoRevision, Administrador quienReviso, LocalDateTime fechaDeRevision) {
    this.estadoRevision = estadoRevision;
    this.quienReviso = quienReviso;
    this.fechaDeRevision = fechaDeRevision;
  }

  public EstadoRevision(PosibleEstado estadoRevision, Administrador quienReviso, LocalDateTime fechaDeRevision, String comentarioSugerencia) {
    this.estadoRevision = estadoRevision;
    this.quienReviso = quienReviso;
    this.fechaDeRevision = fechaDeRevision;
    this.comentarioSugerencia = comentarioSugerencia;
  }
}
