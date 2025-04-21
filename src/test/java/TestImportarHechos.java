import domain.fuentes.FuenteEstatica;
import domain.fuentes.estrategiasFuenteEstatica.EstrategiaCSV;
import domain.Hecho;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestImportarHechos {
  @Test
  @DisplayName("La fuente estatica puede importar hechos con la estrategia de archivo csv")
  public void importarHechos(){
    EstrategiaCSV miEstrategia = new EstrategiaCSV("src/recursos/desastres_sanitarios_contaminacion_argentina.csv", 20);
    FuenteEstatica miFuente = new FuenteEstatica(miEstrategia);
    for (Hecho hechoImportado : miFuente.importarHechos()) {
      System.out.println(hechoImportado);
    }
  }
  @Test
  @DisplayName("La fuente estatica NO puede importar hechos con la estrategia de archivo csv porque el path esta mal")
  public void importarHechosFalla(){
    EstrategiaCSV miEstrategia = new EstrategiaCSV("rutaInvalida\\archivo.csv", 10);
    FuenteEstatica miFuente = new FuenteEstatica(miEstrategia);
    assertThrows(Exception.class, () -> {
      miFuente.importarHechos();
    });
  }
}
