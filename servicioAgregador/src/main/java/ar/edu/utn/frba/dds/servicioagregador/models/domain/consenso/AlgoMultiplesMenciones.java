package ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class AlgoMultiplesMenciones implements IAlgoritmoDeConsenso {

  @Override
  public List<Hecho> consensuarListaDeHechos(Coleccion coleccionAConsensuar) {
    List<Hecho> hechos = coleccionAConsensuar.getHechos();
    List<Hecho> hechosConsensuados = new ArrayList<>();

    // {titulo : List<Hecho>}
    Map<String, List<Hecho>> hechosPorTitulo = hechos.stream().collect(Collectors.groupingBy(Hecho::getTitulo));

    for (Map.Entry<String, List<Hecho>> entry : hechosPorTitulo.entrySet()) {
      List<Hecho> hechosConMismoTitulo = entry.getValue();

      Set<String> fuentesIdentificador = hechosConMismoTitulo.stream()
          .map(h -> h.getFuente().getIdentificador())
          .collect(Collectors.toSet());

      if (fuentesIdentificador.size() >= 2) {
        Hecho primero = hechosConMismoTitulo.get(0);

        boolean todosIguales = hechosConMismoTitulo.stream()
            .allMatch(primero::esIgualA);

        if (todosIguales) {
          hechosConsensuados.add(primero);
        }
      }
    }
    return hechosConsensuados;
  }
}
