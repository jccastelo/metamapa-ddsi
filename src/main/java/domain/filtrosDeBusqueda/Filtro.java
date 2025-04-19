package domain.filtrosDeBusqueda;

import domain.Hecho;

public interface Filtro {
  public Boolean cumpleFiltro(Hecho hecho);
}
