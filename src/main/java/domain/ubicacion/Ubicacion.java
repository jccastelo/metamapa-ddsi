package domain.ubicacion;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Ubicacion {
  private double latitud;
  private double longitud;
  private static double epsilon; //sirve para la exactitud
  private String provincia;
  private String localidad;
  private String calle;
  private Integer altura;

  public Ubicacion(double latitud, double longitud) {
    this.latitud = latitud;
    this.longitud = longitud;
    epsilon = 0.0001;
  }

  //para carga manual
  public Ubicacion(String provincia, String localidad, String calle, int altura) {
    this.provincia = provincia;
    this.localidad = localidad;
    this.calle = calle;
    this.altura = altura;
  }

  public boolean esIgualA(Ubicacion otraUbicacion) {
    return (Math.abs(this.latitud - otraUbicacion.getLatitud()) < epsilon)
        && (Math.abs(this.longitud - otraUbicacion.getLongitud()) < epsilon);
  }




//Para un print
  @Override
  public String toString() {
    return "{ " +
        "lat:" + latitud +
        ", long:" + longitud +
        " }";
  }
}
