package domain.criteriosPertenencia;

import domain.Hecho;

public class CriterioCategoria implements CriterioDePertenencia {
  private String categoria;

  public CriterioCategoria(String categoria) {
    this.categoria = categoria;
  }

  @Override
  public Boolean cumpleCriterio(Hecho hecho) {
    return hecho.getCategorias().stream().anyMatch(categoria -> categoria.equals(this.categoria));
  }
}
