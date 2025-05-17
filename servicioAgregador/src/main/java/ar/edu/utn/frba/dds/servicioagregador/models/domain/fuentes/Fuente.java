package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;

import java.util.List;

public interface Fuente {
  public List<Hecho> importarHechos(); //TODO: IMPLEMENTAR COMUNICACION LAS FUENTES

}
