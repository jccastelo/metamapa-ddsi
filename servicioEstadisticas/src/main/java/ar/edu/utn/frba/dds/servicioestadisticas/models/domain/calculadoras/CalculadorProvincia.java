package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvincia;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculadorProvincia {

  public ResultadoProvincia provinciaConMasHechos(Coleccion coleccion) {

    Map<String, Long> porProvincia = coleccion.getHechos().stream()
        .filter(h -> h.getUbicacion() != null && h.getUbicacion().getProvincia() != null)
        .collect(Collectors.groupingBy(
            h -> h.getUbicacion().getProvincia(),
            Collectors.counting()
        ));

    return porProvincia.entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .map(e -> new ResultadoProvincia(coleccion.getId(), e.getKey(), e.getValue(), LocalDateTime.now()))
        .orElse(null);
  }
}