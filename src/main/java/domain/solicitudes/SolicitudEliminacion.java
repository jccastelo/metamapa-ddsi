package domain.solicitudes;

import domain.Administrador;
import domain.Contribuyente;
import domain.Hecho;
import java.time.LocalDateTime;

public class SolicitudEliminacion {
  private Contribuyente solicitante;
  private Hecho hechoAEliminar;
  private String motivoSolicitud;
  private EstadoSolicitud estadoSolicitud;
  private Administrador revisor;
  private LocalDateTime fechaSolicitud;
  private LocalDateTime fechaRevision;

  public SolicitudEliminacion(Contribuyente solicitante, Hecho hechoAEliminar, String motivoSolicitud) {
    this.solicitante = solicitante;
    this.hechoAEliminar = hechoAEliminar;
    this.motivoSolicitud = motivoSolicitud;
    this.estadoSolicitud = EstadoSolicitud.PENDIENTE;
    this.revisor = null;
    this.fechaSolicitud = LocalDateTime.now();
    this.fechaRevision = null;
  }

  public void eliminarHecho() {
    this.hechoAEliminar.setEstaEliminado(true);
    this.estadoSolicitud = EstadoSolicitud.CONFIRMADA;
    this.fechaRevision = LocalDateTime.now();
  }

  public void rechazarSolicitud() {
    this.estadoSolicitud = EstadoSolicitud.RECHAZADA;
    this.fechaRevision = LocalDateTime.now();
  }
}
