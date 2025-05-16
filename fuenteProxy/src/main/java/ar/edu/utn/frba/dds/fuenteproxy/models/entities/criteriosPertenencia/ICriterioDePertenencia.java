package ar.edu.utn.frba.dds.fuenteproxy.models.entities.criteriosPertenencia;


import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;

public interface ICriterioDePertenencia {

  public Boolean cumpleCriterio(Hecho hecho);
}