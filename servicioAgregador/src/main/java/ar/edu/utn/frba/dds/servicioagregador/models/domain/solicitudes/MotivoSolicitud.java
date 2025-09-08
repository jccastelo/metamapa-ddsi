package ar.edu.utn.frba.dds.servicioagregador.models.domain.solicitudes;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@NoArgsConstructor
@Getter
public class MotivoSolicitud {
  @Column(name = "descripcion", columnDefinition = "text")
  private String descripcion;

  public MotivoSolicitud(String descripcion) {
    checkearLargoMotivo(descripcion);
    this.descripcion = descripcion;
  }

  public void setDescripcion(String descripcion) {
    checkearLargoMotivo(descripcion);
    this.descripcion = descripcion;
  }

  private void checkearLargoMotivo(String motivo) {
    if (motivo.length() < 500) {
      throw new IllegalArgumentException("Motivo de solicitud debe tener 500 characters");
    }
  }
}
