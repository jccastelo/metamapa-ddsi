package ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Ubicacion;
import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("ubicacion")
@NoArgsConstructor
public class CriterioUbicacion extends ICriterioDePertenencia {

  @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  @JoinColumn(name = "ubicacion_id")
  private Ubicacion ubicacion;

  public CriterioUbicacion(Ubicacion ubicacion) {
    this.ubicacion = ubicacion;
  }

  public Double getLatitud() {
    return ubicacion.getLatitud();
  }

  public Double getLongitud() {
    return ubicacion.getLongitud();
  }

  public String getProvincia() {return ubicacion.getProvincia(); }

  public String getLocalidad() {return ubicacion.getLocalidad(); }

  @Override
  public Boolean cumpleCriterio(Hecho hecho) {
    return hecho.getUbicacion().esIgualA(this.ubicacion);
  }
}
