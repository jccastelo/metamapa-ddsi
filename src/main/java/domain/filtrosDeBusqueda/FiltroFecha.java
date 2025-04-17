package domain.filtrosDeBusqueda;

import domain.Hecho;

import java.time.LocalDateTime;

public class FiltroFecha implements Filtro{
    private LocalDateTime fecha;

    public FiltroFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    @Override
    public Boolean cumpleFiltro(Hecho unHecho) {
        return unHecho.getFechaAcontecimiento().equals(fecha);
    }
}
