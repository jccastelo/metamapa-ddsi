package ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class AlgoMayoriaSimple implements IAlgoritmoDeConsenso {

  @Override
  public List<Hecho> consensuarListaDeHechos(Coleccion coleccionAConsensuar) {
    List<Hecho> hechos = coleccionAConsensuar.getHechos();
    List<Hecho> consensuados = new ArrayList<>();

    int totalFuentes = (int) hechos.stream().map(h -> h.getFuente().getId()).distinct().count();
    int minimoConsenso = (int) Math.ceil(totalFuentes / 2.0);

    System.out.println(totalFuentes);
    System.out.println(minimoConsenso);

    List<List<Hecho>> grupos = agruparPorHechosIguales(hechos);

    System.out.println(grupos.size());

    for (List<Hecho> grupo : grupos) {
      Set<String> fuentesId = grupo.stream().map(h -> h.getFuente().getId()).collect(Collectors.toSet());
      if (fuentesId.size() >= minimoConsenso) {
        consensuados.add(grupo.get(0));
      }
    }

    return consensuados;
  }

  private List<List<Hecho>> agruparPorHechosIguales(List<Hecho> hechos) {
    List<List<Hecho>> grupos = new ArrayList<>();

    for (Hecho hecho : hechos) {
      Optional<List<Hecho>> grupoExistente = grupos.stream()
          .filter(grupo -> !grupo.isEmpty() && grupo.get(0).esIgualA(hecho))
          .findFirst();

      if (grupoExistente.isPresent()) {
        grupoExistente.get().add(hecho);
      } else {
        List<Hecho> nuevoGrupo = new ArrayList<>();
        nuevoGrupo.add(hecho);
        grupos.add(nuevoGrupo);
      }
    }

    return grupos.stream().filter(grupo -> !grupo.isEmpty()).collect(Collectors.toList());
  }
}
