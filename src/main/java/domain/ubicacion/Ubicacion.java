package domain.ubicacion;

import lombok.Getter;

@Getter
public class Ubicacion {
    private Float latitud;
    private Float longitud;

    public boolean esIgualA(Ubicacion otraUbicacion) {
        if(otraUbicacion == null) return false;
        return this.latitud.equals(otraUbicacion.getLatitud()) &&
               this.longitud.equals(otraUbicacion.getLongitud());
    }

}
