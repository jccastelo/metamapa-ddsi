package ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AlgoritmoAbsoluta implements IAlgoritmoDeConsenso{
  private Integer horaDeConsensoEnHoras;
  public AlgoritmoAbsoluta(Integer horarioDeConsenso){
    this.horaDeConsensoEnHoras = horarioDeConsenso;
  }
  @Override
  public List<Hecho> consensuarListaDeHechos(Coleccion coleccionAConsensuar) {
    List<Hecho> hechos = coleccionAConsensuar.getHechos();
    List<Hecho> hechosConsensuados = new ArrayList<>();

    // Agrupo por los atributos del hecho que consideramos clave para la igualdad
    Map<String, List<Hecho>> agrupados = hechos.stream().collect(Collectors.groupingBy(Hecho::generarClaveConsenso));

    for (Map.Entry<String, List<Hecho>> entrada : agrupados.entrySet()) {
      List<Hecho> hechosMismoGrupo = entrada.getValue();

      if (hechosMismoGrupo.size() >= coleccionAConsensuar.getFuentes().size()) {

        hechosConsensuados.addAll(hechosMismoGrupo);

      }
    }
    return hechosConsensuados;
  }
}
