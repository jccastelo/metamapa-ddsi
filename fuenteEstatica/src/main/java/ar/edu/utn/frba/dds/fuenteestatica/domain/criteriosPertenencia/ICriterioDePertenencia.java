package ar.edu.utn.frba.dds.fuenteestatica.domain.criteriosPertenencia;

import ar.edu.utn.frba.dds.fuenteestatica.domain.Hecho;

public interface ICriterioDePertenencia {

  public Boolean cumpleCriterio(Hecho hecho);
}