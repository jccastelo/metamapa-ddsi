package ar.edu.utn.frba.dds.servicioagregador.models.domain.solicitudes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Administrador;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class EstadoSolicitud {
  private PosibleEstado posibleEstado;
  private Administrador administrador;
  private LocalDateTime fechaDeRevision;

  public EstadoSolicitud() {
    this.posibleEstado = PosibleEstado.PENDIENTE;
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
