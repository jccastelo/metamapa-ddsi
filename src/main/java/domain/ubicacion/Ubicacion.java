package domain.ubicacion;

import lombok.Getter;

@Getter
public class Ubicacion {
  private double latitud;
  private double longitud;
  private double epsilon; //sirve para la exactitud

  public Ubicacion(double latitud, double longitud) {
    this.latitud = latitud;
    this.longitud = longitud;
    this.epsilon = 0.0001;
  }

  public boolean esIgualA(Ubicacion otraUbicacion) {
    if (otraUbicacion == null) {
      return false;
    }

    return (Math.abs(this.latitud - otraUbicacion.getLatitud()) < epsilon)
        && (Math.abs(this.longitud - otraUbicacion.getLongitud()) < epsilon);
  }




//Para un print
  @Override
  public String toString() {
    return "{ " +
        "lat: " + latitud +
        ", long: " + longitud +
        " }";
  }
}
