package domain.solicitudes;

import domain.Administrador;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class Revision {
  private EstadoSolicitud estadoSolicitud;
  private Administrador administrador;
  private LocalDateTime fechaDeRevision;

  public Revision() {
    this.estadoSolicitud = EstadoSolicitud.PENDIENTE;
  }

  public Revision(EstadoSolicitud estadoSolicitud, Administrador administrador, LocalDateTime fechaDeRevision) {
    this.estadoSolicitud = estadoSolicitud;
    this.administrador = administrador;
    this.fechaDeRevision = fechaDeRevision;
  }
}
