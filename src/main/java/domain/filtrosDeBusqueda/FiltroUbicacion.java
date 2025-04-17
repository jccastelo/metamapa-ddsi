package domain.filtrosDeBusqueda;

import domain.Hecho;
import domain.ubicacion.Ubicacion;

public class FiltroUbicacion implements Filtro{
    private Ubicacion ubicacion;

    public FiltroUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public Boolean cumpleFiltro(Hecho unHecho) {

        return unHecho.getUbicacion().esIgualA(ubicacion);
    }


}
