package domain.filtrosDeBusqueda;

import domain.Hecho;

public class FiltroTitulo implements Filtro {

  private String titulo;

  public FiltroTitulo(String titulo) {
    this.titulo = titulo;
  }

  @Override
  public Boolean cumpleFiltro(Hecho unHecho) {
    return this.titulo.toLowerCase().equals(unHecho.getTitulo().toLowerCase());
  }

}
