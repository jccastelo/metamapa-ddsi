package ar.edu.utn.frba.dds.fuenteestatica;

import static org.junit.jupiter.api.Assertions.*;

import ar.edu.utn.frba.dds.fuenteestatica.domain.Hecho;
import ar.edu.utn.frba.dds.fuenteestatica.domain.exceptions.ErrorImportacionCSVException;
import ar.edu.utn.frba.dds.fuenteestatica.domain.fuentes.FuenteEstatica;
import ar.edu.utn.frba.dds.fuenteestatica.domain.fuentes.estrategiasFuenteEstatica.Archivo;
import ar.edu.utn.frba.dds.fuenteestatica.domain.fuentes.estrategiasFuenteEstatica.EstrategiaCSV;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TestImportarHechos {
  @Test
  @DisplayName("La fuente estatica puede importar hechos con la estrategia de archivo csv")
  public void importarHechos(){
    Archivo archivoNuevo = new Archivo("desastres_sanitarios_contaminacion_argentina.csv", 1024);
    EstrategiaCSV miEstrategia = new EstrategiaCSV(archivoNuevo ,20);
    FuenteEstatica miFuente = new FuenteEstatica("src/main/resources/static",miEstrategia);
    for (Hecho hechoImportado : miFuente.importarHechos()) {
      System.out.println(hechoImportado);
    }
  }
  @Test
  @DisplayName("La fuente estatica NO puede importar hechos con la estrategia de archivo csv porque el path esta mal")
  public void importarHechosFalla(){
    Archivo archivoNuevo = new Archivo("archivo.csv", 1024);
    EstrategiaCSV miEstrategia = new EstrategiaCSV(archivoNuevo, 10);
    FuenteEstatica miFuente = new FuenteEstatica("rutaInvalida",miEstrategia);
    assertThrows(ErrorImportacionCSVException.class, () -> {
      miFuente.importarHechos();
    });
  }
}
