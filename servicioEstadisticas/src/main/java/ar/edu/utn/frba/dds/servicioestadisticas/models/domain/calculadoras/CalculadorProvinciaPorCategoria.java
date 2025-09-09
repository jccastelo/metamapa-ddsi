package ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvinciaPorCategoria;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculadorProvinciaPorCategoria {

  public ResultadoProvinciaPorCategoria provinciaConMasHechos(List<Hecho> hechos, String categoria) {

    Map<String, Long> conteoPorProvincia = hechos.stream()
        .filter(h -> h.getCategoria() != null
            && h.getCategoria().getNombre() != null
            && h.getCategoria().getNombre().equals(categoria)
            && h.getUbicacion() != null
            && h.getUbicacion().getProvincia() != null)
        .collect(Collectors.groupingBy(
            h -> h.getUbicacion().getProvincia(),
            Collectors.counting()
        ));

    return conteoPorProvincia.entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .map(e -> new ResultadoProvinciaPorCategoria(
            categoria,
            e.getKey(),
            e.getValue(),
            LocalDateTime.now()
        ))
        .orElse(null);
  }
}