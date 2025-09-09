package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.SolicitudEliminacion;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoSpam;

import java.util.List;

public class CalculadorSpam {

  public ResultadoSpam calcular(List<SolicitudEliminacion> solicitudes) {
    Integer cantidad = solicitudes.stream().filter(SolicitudEliminacion::esSpam).toList().size();
    return new ResultadoSpam(cantidad);
  }
}
