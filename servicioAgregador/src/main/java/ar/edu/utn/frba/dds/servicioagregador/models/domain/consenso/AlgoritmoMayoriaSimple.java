package ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import java.util.List;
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
    return null;
  }
}
