package ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.Getter;
import lombok.Setter;

public class AlgoritmoMayoriaSimple implements IAlgoritmoDeConsenso{
  /*mayoría simple: si al menos la mitad de las fuentes contienen el mismo hecho, se lo considera consensuado;*/
  @Getter
  @Setter
  private Integer horaDeConsensoEnHoras;
  public AlgoritmoMayoriaSimple(Integer horarioDeConsenso){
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

      if (hechosMismoGrupo.size() >= coleccionAConsensuar.getFuentes().size()/2) {

        hechosConsensuados.addAll(hechosMismoGrupo);

      }
    }
    return hechosConsensuados;
  }
}
