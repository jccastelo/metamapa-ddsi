package ar.edu.utn.frba.dds.servicioagregador.models.domain.solicitudes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Administrador;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "solicitud_eliminacion")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class SolicitudEliminacion {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL) // TODO sacar cdo armemos bn esto
  @JoinColumn(name = "solicitante_id")
  private Contribuyente solicitante;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "hecho_id")
  private Hecho hechoAEliminar;

  @Embedded
  private MotivoSolicitud motivoSolicitud;

  @Column(name = "fecha_solicitud")
  private LocalDateTime fechaSolicitud;

  @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  @JoinColumn(name = "solicitud_id")
  @OrderBy("fechaDeRevision ASC")
  private List<EstadoSolicitud> estadosDeSolicitud;

  @Column(name = "esSpam")
  private Boolean esSpam;


  public SolicitudEliminacion(Contribuyente solicitante, Hecho hechoAEliminar, MotivoSolicitud motivoSolicitud) {
    this.solicitante = solicitante;
    this.hechoAEliminar = hechoAEliminar;
    this.motivoSolicitud = motivoSolicitud;
    this.estadosDeSolicitud = new ArrayList<>();
    this.fechaSolicitud = LocalDateTime.now();
    this.esSpam = false;
  }

  public void aceptarSolicitud(Administrador administrador) {
    this.hechoAEliminar.setEstaEliminado(true);
    this.estadosDeSolicitud.add(new EstadoSolicitud(PosibleEstado.CONFIRMADA, administrador));
  }

  public void rechazarSolicitud(Administrador administrador) {
    this.hechoAEliminar.setEstaEliminado(false);
    this.estadosDeSolicitud.add(new EstadoSolicitud(PosibleEstado.RECHAZADA, administrador));
  }

  public void rechazarPorSpam() {
    this.hechoAEliminar.setEstaEliminado(false);
    this.esSpam = true;
    this.estadosDeSolicitud.add(new EstadoSolicitud(PosibleEstado.RECHAZADA));
  }

  public void agregarEstadoPendiente() {
    this.estadosDeSolicitud.add(new EstadoSolicitud());
  }

  public PosibleEstado getEstadoSolicitudActual() {
    return this.estadosDeSolicitud.get(this.estadosDeSolicitud.size() - 1).getPosibleEstado();
  }

  public LocalDateTime getFechaUltimaRevision() {
    if (this.estadosDeSolicitud.size() == 1) {
      throw new RuntimeException("Esta solicitud no tiene fechas de revisión aún.");
    }
    return this.getUltimoEstadoSolicitud().getFechaDeRevision();
  }

  public EstadoSolicitud getUltimoEstadoSolicitud() {
    return this.estadosDeSolicitud.get(this.estadosDeSolicitud.size() - 1);
  }
}
