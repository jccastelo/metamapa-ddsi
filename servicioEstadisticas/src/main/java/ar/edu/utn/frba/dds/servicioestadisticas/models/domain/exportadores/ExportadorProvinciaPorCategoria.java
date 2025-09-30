package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.exportadores;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvincia;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvinciaPorCategoria;

import java.nio.charset.StandardCharsets;
import java.util.List;

public class ExportadorProvinciaPorCategoria {

  public byte[] exportar(List<ResultadoProvinciaPorCategoria> resultados) {
    StringBuilder sb = new StringBuilder();
    sb.append("Provincia,Cantidad,Fecha\n");

    for (ResultadoProvinciaPorCategoria r : resultados) {
      sb.append(r.getProvincia()).append(",");
      sb.append(r.getCantidad()).append(",");
      sb.append(r.getTimestamp()).append("\n");
    }

    return sb.toString().getBytes(StandardCharsets.UTF_8);
  }

}
