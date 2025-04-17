package domain.filtrosDeBusqueda;

import domain.Hecho;

public class FiltroTexto implements Filtro{

    private String texto;

    public FiltroTexto(String texto) {
        this.texto = texto;
    }
    @Override
    public Boolean cumpleFiltro(Hecho unHecho) { //titulo o descripcion
        return unHecho.contieneTexto(texto);
    }
}
