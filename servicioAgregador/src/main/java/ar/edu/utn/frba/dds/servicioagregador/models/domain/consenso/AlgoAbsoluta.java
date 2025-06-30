package ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AlgoAbsoluta implements  IAlgoritmoDeConsenso {

  @Override
  public List<Hecho> consensuarListaDeHechos(Coleccion coleccionAConsensuar) {
    List<Hecho> hechos = coleccionAConsensuar.getHechos();
    Set<String> fuentesId = coleccionAConsensuar.getFuentes().stream().map(Fuente::getIdentificador).collect(Collectors.toSet());

    List<Hecho> consensuados = new ArrayList<>();
    Set<Hecho> yaEvaluados = new HashSet<>();

    for (Hecho h : hechos) {

      if (yaEvaluados.stream().anyMatch(e -> e.esIgualA(h))) {
        continue;
      }

      Set<String> fuentesIdQueLoContienen = hechos.stream()
          .filter(e -> e.esIgualA(h))
          .map(hecho -> hecho.getFuente().getIdentificador())
          .collect(Collectors.toSet());

      if (fuentesIdQueLoContienen.equals(fuentesId)) {
        consensuados.add(h);
      }

      yaEvaluados.add(h);
    }

    return consensuados;
  }

}
