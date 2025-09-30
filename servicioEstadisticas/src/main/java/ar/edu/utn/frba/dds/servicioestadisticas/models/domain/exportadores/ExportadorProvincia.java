package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.exportadores;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvincia;

import java.nio.charset.StandardCharsets;
import java.util.List;

public class ExportadorProvincia {

  public byte[] exportar(List<ResultadoProvincia> resultados) {
    StringBuilder sb = new StringBuilder();
    sb.append("Coleccion,Provincia,Cantidad,Fecha\n");

    for (ResultadoProvincia r : resultados) {
      sb.append(r.getColeccionId()).append(",");
      sb.append(r.getProvincia()).append(",");
      sb.append(r.getCantidad()).append(",");
      sb.append(r.getTimestamp()).append("\n");
    }

    return sb.toString().getBytes(StandardCharsets.UTF_8);
  }

}
