package domain.filtrosDeBusqueda;

import domain.Hecho;

public class FiltroCategoria implements Filtro{
  private String categoria;

  public FiltroCategoria(String categoria) {
    this.categoria = categoria;
  }

  @Override
  public Boolean cumpleFiltro(Hecho unHecho) {
    return unHecho.getCategorias().contains(categoria) ;
  }
}
