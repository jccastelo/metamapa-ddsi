package ar.edu.utn.frba.dds.servicioagregador.models.domain.filtrosDeBusqueda;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Categoria;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Etiqueta;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.rangoFechas.RangoFechas;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Ubicacion;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

@Setter
public class Filtro {
  private Categoria categoria;
  private Ubicacion ubicacion;
  private RangoFechas rangoFechasAcontecimiento;
  private RangoFechas rangoFechasCarga;
  private List<Etiqueta> etiquetas;

  public Filtro() {
    this.etiquetas = new ArrayList<>();
  }

  public boolean cumpleFiltro(Hecho hecho) {
    return filtros().allMatch(p -> p.test(hecho));
  }

  private Stream<Predicate<Hecho>> filtros() {
    return Stream.of(
        h -> categoria == null ||
            (h.getCategoria() != null &&
                h.getCategoria().getNombre() != null &&
                h.getCategoria().getNombre().equals(categoria.getNombre())),
        h -> ubicacion == null || ubicacion.esIgualA(h.getUbicacion()),
        h -> rangoFechasAcontecimiento == null || rangoFechasAcontecimiento.estaEntre(h.getFechaAcontecimiento()),
        h -> rangoFechasCarga == null || rangoFechasCarga.estaEntre(h.getFechaDeCarga()),
        h -> etiquetas.isEmpty() || h.getEtiquetas().containsAll(etiquetas)
    );
  }

  public void agregarEtiqueta(Etiqueta etiqueta) {
    this.etiquetas.add(etiqueta);
  }

}
