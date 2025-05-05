package domain.solicitudes;

import domain.Contribuyente;
import domain.Administrador;
import domain.Hecho;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class SolicitudEliminacion {
  private Contribuyente solicitante;
  private Hecho hechoAEliminar;
  private MotivoSolicitud motivoSolicitud;
  private LocalDateTime fechaSolicitud;
  private List<Revision> revisiones;


  public SolicitudEliminacion(Contribuyente solicitante, Hecho hechoAEliminar, MotivoSolicitud motivoSolicitud) {
    this.solicitante = solicitante;
    this.hechoAEliminar = hechoAEliminar;
    this.motivoSolicitud = motivoSolicitud;
    this.revisiones = new ArrayList<>();
    this.fechaSolicitud = LocalDateTime.now();
  }

  public void aceptarSolicitud(LocalDateTime fechaDeRevision, Administrador administrador) {
    this.hechoAEliminar.setEstaEliminado(true);
    this.revisiones.add(new Revision(EstadoSolicitud.CONFIRMADA, administrador, fechaDeRevision));
  }

  public void rechazarSolicitud(LocalDateTime fechaDeRevision, Administrador administrador) {
    this.hechoAEliminar.setEstaEliminado(false);
    this.revisiones.add(new Revision(EstadoSolicitud.RECHAZADA, administrador, fechaDeRevision));
  }

  public EstadoSolicitud getEstadoSolicitudActual() {
    if (this.revisiones.isEmpty()) {
      return EstadoSolicitud.PENDIENTE;
      }
    return this.revisiones.get(this.revisiones.size() - 1).getEstadoSolicitud();
  }

  public LocalDateTime getFechaUltimaRevision() {
    return this.getUltimaRevision().getFechaDeRevision();
  }

  public Revision getUltimaRevision() {
    if (this.revisiones.isEmpty()) {
      throw new RuntimeException("Esta solicitud no tiene revisiones aún.");
    }
    return this.revisiones.get(this.revisiones.size() - 1);
  }
}
