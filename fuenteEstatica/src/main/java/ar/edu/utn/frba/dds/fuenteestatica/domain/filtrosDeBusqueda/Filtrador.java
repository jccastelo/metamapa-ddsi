package ar.edu.utn.frba.dds.fuenteestatica.domain.filtrosDeBusqueda;

import ar.edu.utn.frba.dds.fuenteestatica.domain.Coleccion;
import ar.edu.utn.frba.dds.fuenteestatica.domain.Hecho;

import java.util.List;
import java.util.stream.Collectors;

public class Filtrador {

  public List<Hecho> filtrar(Coleccion coleccion, Filtro filtro) {
    return coleccion.getHechos()
        .stream()
        .filter(hecho -> filtro.cumpleFiltro(hecho))
        .collect(Collectors.toList());
  }
}