package ar.edu.utn.frba.dds.servicioestadisticas.models.domain;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculadorProvincia {

  public ResultadoHoraPorCategoria horaConMasHechos(List<Hecho> hechos, String categoria) {
    Map<Integer, Long> porHora = hechos.stream()
        .filter(h -> h.getCategoria().stream().anyMatch(c -> c.getNombre().equals(categoria)))
        .collect(Collectors.groupingBy(h -> h.getFechaAcontecimiento().getHour(), Collectors.counting()));

    return porHora.entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .map(e -> new ResultadoHoraPorCategoria(categoria, e.getKey(), e.getValue(), LocalDateTime.now()))
        .orElse(null);
  }
}