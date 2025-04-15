package domain.filtrosDeBusqueda;

import domain.Hecho;

import java.time.LocalDateTime;

public class FiltroFecha implements Filtro{
    private LocalDateTime fecha;
    @Override
    public Boolean cumpleFiltro(Hecho unHecho) {
        return null;
    }
}
