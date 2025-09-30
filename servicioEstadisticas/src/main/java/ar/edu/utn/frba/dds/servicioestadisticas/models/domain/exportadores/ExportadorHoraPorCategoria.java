package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.exportadores;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoHoraPorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvinciaPorCategoria;

import java.nio.charset.StandardCharsets;
import java.util.List;

public class ExportadorHoraPorCategoria {

  public byte[] exportar(List<ResultadoHoraPorCategoria> resultados) {
    StringBuilder sb = new StringBuilder();
    sb.append("Hora,Cantidad,Fecha\n");

    for (ResultadoHoraPorCategoria r : resultados) {
      sb.append(r.getHora()).append(",");
      sb.append(r.getCantidad()).append(",");
      sb.append(r.getTimestamp()).append("\n");
    }

    return sb.toString().getBytes(StandardCharsets.UTF_8);
  }

}
