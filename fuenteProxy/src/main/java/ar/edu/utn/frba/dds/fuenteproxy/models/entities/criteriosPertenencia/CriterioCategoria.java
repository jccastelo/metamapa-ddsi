package ar.edu.utn.frba.dds.fuenteproxy.models.entities.criteriosPertenencia;


import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Categoria;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;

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
