import domain.fuentes.FuenteEstatica;
import domain.fuentes.estrategiasFuenteEstatica.EstrategiaCSV;
import domain.Hecho;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TestImportarHechos {
  @Test
  @DisplayName("La fuente estatica puede importar hechos con la estrategia de archivo csv")
  public void importarHechos(){
    EstrategiaCSV miEstrategia = new EstrategiaCSV("C:\\Users\\usuario\\Desktop\\TP Diseño\\2025-tpa-ma-ma-grupo-09\\src\\desastres_sanitarios_contaminacion_argentina - desastres_sanitarios_contaminacion_argentina.csv", 10);
    FuenteEstatica miFuente = new FuenteEstatica(miEstrategia);
    for (Hecho hechoImportado : miFuente.importarHechos()) {
      System.out.printf("Titulo: %s, Descripcion: %s, Latitud: %f, Longitud: %f \n", hechoImportado.getTitulo(),hechoImportado.getDescripcion(), hechoImportado.getUbicacion().getLatitud(), hechoImportado.getUbicacion().getLongitud());
    }
  }
}
