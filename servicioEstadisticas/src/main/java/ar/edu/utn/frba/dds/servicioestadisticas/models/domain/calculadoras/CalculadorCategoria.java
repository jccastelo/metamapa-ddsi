package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoCategoria;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculadorCategoria {

  public ResultadoCategoria categoriaConMasHechos(List<Hecho> hechos) {

    Map<String, Long> conteoPorCategoria = hechos.stream()
        .filter(h -> h.getCategoria() != null && h.getCategoria().getNombre() != null)
        .collect(Collectors.groupingBy(
            h -> h.getCategoria().getNombre(),
            Collectors.counting()
        ));

    return conteoPorCategoria.entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .map(e -> new ResultadoCategoria(e.getKey(), e.getValue()))
        .orElse(null);
  }
}