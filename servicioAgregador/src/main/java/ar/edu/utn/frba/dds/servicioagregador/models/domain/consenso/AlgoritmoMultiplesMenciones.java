package ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.Getter;
import lombok.Setter;

public class AlgoritmoMultiplesMenciones implements IAlgoritmoDeConsenso {
  @Getter
  @Setter
  private Integer horaDeConsensoEnHoras;
  public AlgoritmoMultiplesMenciones(Integer horarioDeConsenso){
    this.horaDeConsensoEnHoras = horarioDeConsenso;
  }
  @Override
  public List<Hecho> consensuarListaDeHechos(Coleccion coleccionAConsensuar) {
    List<Hecho> hechos = coleccionAConsensuar.getHechos();
    List<Hecho> hechosConsensuados = new ArrayList<>();

    // Agrupo por "clave de igualdad" que representa los atributos relevantes del hecho
    Map<String, List<Hecho>> agrupados = hechos.stream().collect(Collectors.groupingBy(Hecho::generarClaveConsenso));

    //Por cada grupo de hechos con la misma clave verifico si se pueden consensuar
    for (Map.Entry<String, List<Hecho>> entrada : agrupados.entrySet()) {

      List<Hecho> hechosMismoGrupo = entrada.getValue();


      // Junto las IDs de las fuentes que reportaron este hecho
      /*Set<String> idsFuentes = hechosMismoGrupo.stream()
          .map(h -> h.getFuenteDeOrigen().getId().toString())
          .collect(Collectors.toSet());
*/
      // Si al menos dos fuentes distintas lo reportaron, posible consenso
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
