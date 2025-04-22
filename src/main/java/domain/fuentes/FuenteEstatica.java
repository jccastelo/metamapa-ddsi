package domain.fuentes;

import domain.Hecho;
import domain.fuentes.estrategiasFuenteEstatica.EstrategiaImportacionEstatica;
import java.util.List;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class FuenteEstatica implements Fuente {

  private EstrategiaImportacionEstatica estartegiaDeImportacion;
  public FuenteEstatica() {}

  @Override
  public List<Hecho> importarHechos() {
    return estartegiaDeImportacion.leerArchivo();
  }

  @Override
  public String toString() {
    return "Estatica";
  }

}
