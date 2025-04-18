package domain.fuentes;

import domain.Hecho;

import java.util.List;

public class FuenteProxy implements Fuente{

  public FuenteProxy() {}

  @Override
  public List<Hecho> importarHechos() {
    return null;
  }

  @Override
  public String toString() {
    return "Proxy";
  }
}
