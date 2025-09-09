package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoHoraPorCategoria;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculadorHoraPorCategoria {

  public ResultadoHoraPorCategoria horaConMasHechos(List<Hecho> hechos, String categoria) {

    Map<Integer, Long> conteoPorHora = hechos.stream()
        .filter(h -> h.getCategoria() != null
            && h.getCategoria().getNombre() != null
            && h.getCategoria().getNombre().equals(categoria)
            && h.getFechaAcontecimiento() != null)
        .collect(Collectors.groupingBy(
            h -> h.getFechaAcontecimiento().getHour(),
            Collectors.counting()
        ));

    return conteoPorHora.entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .map(e -> new ResultadoHoraPorCategoria(categoria, e.getKey(), e.getValue(), LocalDateTime.now()))
        .orElse(null);
  }
}