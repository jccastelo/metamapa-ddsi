package ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import java.util.List;

public interface IAlgoritmoDeConsenso {
  List<Hecho> consensuarListaDeHechos(Coleccion coleccionAConsensuar);
  //todo revisar en cada caso si agregar un representante de los iguales o todos
}
