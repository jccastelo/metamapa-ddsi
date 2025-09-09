package ar.edu.utn.frba.dds.servicioestadisticas.models.domain;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculadorCategoria {

  public ResultadoSpam contarSpam(List<SolicitudDeEliminacion> solicitudes) {
    long cantidadSpam = solicitudes.stream()
        .filter(s -> s.getUltimoEstadoSolicitud().esSpam())
        .count();

    return new ResultadoSpam(cantidadSpam, LocalDateTime.now());
  }
}