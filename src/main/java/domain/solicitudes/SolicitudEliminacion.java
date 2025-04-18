package domain.solicitudes;

import domain.Administrador;
import domain.Contribuyente;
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
  private Administrador revisor; //TODO: discutir en grupo si eliminamos o no esta variable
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
