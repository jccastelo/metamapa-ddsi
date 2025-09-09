package ar.edu.utn.frba.dds.servicioestadisticas.models.domain;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculadorProvinciaPorCategoria {

  public ResultadoProvinciaPorCategoria provinciaConMasHechos(List<Hecho> hechos, String categoria) {
    Map<String, Long> porProvincia = hechos.stream()
        .filter(h -> h.getCategoria().stream().anyMatch(c -> c.getNombre().equals(categoria)))
        .collect(Collectors.groupingBy(h -> h.getUbicacion().getProvincia(), Collectors.counting()));

    return porProvincia.entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .map(e -> new ResultadoProvinciaPorCategoria(categoria, e.getKey(), e.getValue(), LocalDateTime.now()))
        .orElse(new ResultadoProvinciaPorCategoria(null);
  }
}