package domain.filtrosDeBusqueda;

import domain.Categoria;
import domain.Hecho;

public class FiltroCategoria implements Filtro{
    private Categoria categoria;

    @Override
    public Boolean cumpleFiltro(Hecho unHecho) {
        return unHecho.getCategorias().contains(categoria) ; //aca tengo un poco de acoplamiento pero no mucho. obtengo la categoria desde el getter
    }
}
