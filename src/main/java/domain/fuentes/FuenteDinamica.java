package domain.fuentes;

import domain.Hecho;
import java.util.List;

public class FuenteDinamica implements Fuente {

  public FuenteDinamica() {
  }

  @Override
  public List<Hecho> importarHechos() {
    return null;
  }

  @Override
  public String toString() {
    return "Dinamica";
  }
}


