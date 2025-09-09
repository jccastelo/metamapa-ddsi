package ar.edu.utn.frba.dds.servicioestadisticas.models.domain;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculadorCategoria {

  public ResultadoCategoria categoriaConMasHechos(List<Hecho> hechos) {
    Map<String, Long> porCategoria = hechos.stream()
        .flatMap(h -> h.getCategoria().stream())
        .collect(Collectors.groupingBy(c -> c.getNombre(), Collectors.counting()));

    return porCategoria.entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .map(e -> new ResultadoCategoria(null, e.getKey(), LocalDateTime.now()))
        .orElse(null);
  }
}