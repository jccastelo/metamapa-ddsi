package domain.fuentes;

import domain.Hecho;
import java.util.List;

public class FuenteEstatica implements Fuente {

  public FuenteEstatica() {}

  @Override
  public List<Hecho> importarHechos() {
    return null;
  }

  @Override
  public String toString() {
    return "Estatica";
  }

}
