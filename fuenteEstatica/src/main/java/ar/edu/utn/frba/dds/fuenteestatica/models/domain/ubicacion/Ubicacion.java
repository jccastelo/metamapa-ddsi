package ar.edu.utn.frba.dds.fuenteestatica.models.domain.ubicacion;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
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

  @Column(name = "provincia", nullable = true)
  private String provincia;

  @Column(name = "localidad", nullable = true)
  private String localidad;

  @Column(name = "calle", nullable = true)
  private String calle;

  @Column(name = "altura", nullable = true)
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
    return this.coordenadas.estaCercaDe(otraUbicacion.getCoordenadas(), 0.05);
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
