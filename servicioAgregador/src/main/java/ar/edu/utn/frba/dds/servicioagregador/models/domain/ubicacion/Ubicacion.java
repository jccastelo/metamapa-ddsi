package ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ubicacion")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Ubicacion {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Embedded
  private Coordenadas coordenadas;

  @Column(name = "provincia")
  private String provincia;

  @Column(name = "localidad")
  private String localidad;

  @Column(name = "calle")
  private String calle;

  @Column(name = "altura")
  private Integer altura;

  public Ubicacion(Coordenadas coordenadas) {
    this.coordenadas = coordenadas;
  }

  //para carga manual
  public Ubicacion(String provincia, String localidad, String calle, int altura) {
    this.provincia = provincia;
    this.localidad = localidad;
    this.calle = calle;
    this.altura = altura;
  }

  public Double getLatitud() {
    return coordenadas.getLatitud();
  }

  public Double getLongitud() {
    return coordenadas.getLongitud();
  }

  public boolean esIgualA(Ubicacion otraUbicacion) {
    //return this.coordenadas.estaCercaDe(otraUbicacion.getCoordenadas(), 0.05);

    boolean cumple = false;

    if (this.provincia != null && otraUbicacion.getProvincia() != null) {
      cumple = this.provincia.equals(otraUbicacion.getProvincia());
    }

    if (this.localidad != null && otraUbicacion.getLocalidad() != null) {
      cumple = this.localidad.equals(otraUbicacion.getLocalidad());
    }

    return cumple;

    }




//Para un print
  @Override
  public String toString() {
    return "{ " +
        "lat:" + this.coordenadas.getLatitud() +
        ", long:" + this.coordenadas.getLongitud() +
        " }";
  }
}
