package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados;

import com.opencsv.bean.StatefulBeanToCsvBuilder;
import java.io.FileWriter;
import java.io.Writer;
import com.opencsv.bean.StatefulBeanToCsv;
import java.util.List;


public class ExportadorDeResultados {
  public <T> void exportarCSV(String rutaDestino, List<T> resultados) {
    try (Writer writer = new FileWriter(rutaDestino)) {
      StatefulBeanToCsv<T> beanToCsv = new StatefulBeanToCsvBuilder<T>(writer)
          .withApplyQuotesToAll(false)
          .build();

      beanToCsv.write(resultados);
    } catch (Exception e) {
      throw new RuntimeException("Error al exportar el archivo CSV", e);
    }
  }
}
