package ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AlgoritmoMultiplesMencionesNuevo implements IAlgoritmoDeConsenso{
  @Override
  public List<Hecho> consensuarListaDeHechos(Coleccion coleccionAConsensuar) {
    List<Hecho> hechos = coleccionAConsensuar.getHechos();
    List<Hecho> hechosConsensuados = new ArrayList<>();

    // Agrupo por "clave de igualdad" que representa los atributos relevantes del hecho
    Map<String, List<Hecho>> agrupados = hechos.stream().collect(Collectors.groupingBy(Hecho::generarClaveConsenso));

    for (Map.Entry<String, List<Hecho>> entrada : agrupados.entrySet()) {
      List<Hecho> hechosMismoGrupo = entrada.getValue();

      if (hechosMismoGrupo.size() >= 2) {

        // Busco si existe ALGÚN otro hecho con el mismo título pero atributos diferentes
        boolean hayConflicto = hechos.stream()
            .filter(h -> h.getTitulo().equals(hechosMismoGrupo.get(0).getTitulo()))
            .anyMatch(h -> !h.generarClaveConsenso().equals(entrada.getKey()));

        if (!hayConflicto) {
          hechosConsensuados.addAll(hechosMismoGrupo);
        }
      }
    }
    return hechosConsensuados;
  }
}
