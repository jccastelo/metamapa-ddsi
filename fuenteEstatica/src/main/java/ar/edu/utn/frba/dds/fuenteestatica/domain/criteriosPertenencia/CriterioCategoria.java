package ar.edu.utn.frba.dds.fuenteestatica.domain.criteriosPertenencia;

import ar.edu.utn.frba.dds.fuenteestatica.domain.Categoria;
import ar.edu.utn.frba.dds.fuenteestatica.domain.Hecho;

public class CriterioCategoria implements ICriterioDePertenencia {
  private Categoria categoria;

  public CriterioCategoria(Categoria categoria) {
    this.categoria = categoria;
  }

  @Override
  public Boolean cumpleCriterio(Hecho hecho) {
    return hecho.getCategorias().stream().anyMatch(categoria -> categoria.equals(this.categoria));
  }
}
