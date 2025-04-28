package domain.solicitudes;

import domain.Contribuyente;
import domain.Administrador;
import domain.Hecho;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class SolicitudEliminacion {
  private Contribuyente solicitante;
  private Hecho hechoAEliminar;
  private String motivoSolicitud;
  private EstadoSolicitud estadoSolicitud;
  private LocalDateTime fechaSolicitud;
  private LocalDateTime fechaRevision;
  private Administrador administrador;

  public SolicitudEliminacion(Contribuyente solicitante, Hecho hechoAEliminar, String motivoSolicitud) {
    if (motivoSolicitud.length() < 500) {
      throw new IllegalArgumentException("Motivo de solicitud debe tener 500 characters");
    }
    this.solicitante = solicitante;
    this.hechoAEliminar = hechoAEliminar;
    this.motivoSolicitud = motivoSolicitud;
    this.estadoSolicitud = EstadoSolicitud.PENDIENTE;
    this.fechaSolicitud = LocalDateTime.now();
    this.fechaRevision = null;
  }

  public void aceptarSolicitud(LocalDateTime fechaDeRevision) {
    this.hechoAEliminar.setEstaEliminado(true);
    this.estadoSolicitud = EstadoSolicitud.CONFIRMADA;
    this.fechaRevision = fechaDeRevision;
  }

  public void rechazarSolicitud(LocalDateTime fechaDeRevision) {
    this.estadoSolicitud = EstadoSolicitud.RECHAZADA;
    this.fechaRevision = fechaDeRevision;
  }
}
