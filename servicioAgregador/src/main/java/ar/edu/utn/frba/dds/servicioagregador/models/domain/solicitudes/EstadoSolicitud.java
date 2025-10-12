package ar.edu.utn.frba.dds.servicioagregador.models.domain.solicitudes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Administrador;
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
@Table(name = "estado_solicitud")
@AllArgsConstructor
@Getter
public class EstadoSolicitud {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Enumerated(EnumType.STRING)
  @Column(name = "posible_estado")
  private PosibleEstado posibleEstado;

  @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL) //TODO sacar tmb cuando lo armemos bien
  @JoinColumn(name = "administrador_id")
  private Administrador administrador;

  @Column(name = "fecha_de_revision")
  private LocalDateTime fechaDeRevision;

  public EstadoSolicitud() {
    this.posibleEstado = PosibleEstado.PENDIENTE;
    this.fechaDeRevision = LocalDateTime.now();
  }

  public EstadoSolicitud(PosibleEstado posibleEstado, Administrador administrador) {
    this.posibleEstado = posibleEstado;
    this.administrador = administrador;
    this.fechaDeRevision = LocalDateTime.now();
  }

  public EstadoSolicitud(PosibleEstado posibleEstado) {
    this.posibleEstado = posibleEstado;
    this.fechaDeRevision = LocalDateTime.now();
  }
}
