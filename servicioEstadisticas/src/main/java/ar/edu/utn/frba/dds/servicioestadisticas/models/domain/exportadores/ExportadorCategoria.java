package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.exportadores;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoCategoria;

import java.nio.charset.StandardCharsets;
import java.util.List;

public class ExportadorCategoria {

  public byte[] exportar(List<ResultadoCategoria> resultados) {
    StringBuilder sb = new StringBuilder();
    sb.append("Categoria,Cantidad,Fecha\n");

    for (ResultadoCategoria r : resultados) {
      sb.append(r.getCategoria()).append(",");
      sb.append(r.getCantidad()).append(",");
      sb.append(r.getTimestamp()).append("\n");
    }

    return sb.toString().getBytes(StandardCharsets.UTF_8);
  }

}
