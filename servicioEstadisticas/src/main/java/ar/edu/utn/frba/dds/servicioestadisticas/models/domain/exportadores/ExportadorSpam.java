package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.exportadores;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoSpam;

import java.nio.charset.StandardCharsets;
import java.util.List;

public class ExportadorSpam {

  public byte[] exportar(List<ResultadoSpam> resultados) {
    StringBuilder sb = new StringBuilder();
    sb.append("Cantidad,Fecha\n");

    for (ResultadoSpam r : resultados) {
      sb.append(r.getCantidad()).append(",");
      sb.append(r.getTimestamp()).append("\n");
    }

    return sb.toString().getBytes(StandardCharsets.UTF_8);
  }

}
