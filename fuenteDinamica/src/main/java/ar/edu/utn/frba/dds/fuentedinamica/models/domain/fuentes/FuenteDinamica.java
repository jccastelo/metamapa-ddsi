package ar.edu.utn.frba.dds.fuentedinamica.models.domain.fuentes;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter@Setter
@AllArgsConstructor
public class FuenteDinamica implements Fuente {
  private List<Hecho> hechos;
  private Long id;

  public FuenteDinamica() {}
  @Override
  public List<Hecho> importarHechos() {
    return null; //TODO
  }

  public void agregarHecho(Hecho hecho) {
    this.hechos.add(hecho);
  }

  public void modificarHecho(Hecho hecho) {
    //TODO
  }

  @Override
  public String toString() {
    return "Dinamica";
  }

}