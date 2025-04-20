package domain;

import domain.criteriosPertenencia.CriterioDePertenencia;
import domain.filtrosDeBusqueda.Filtro;
import domain.fuentes.Fuente;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Coleccion {
  private String titulo;
  private String descripcion;
  private CriterioDePertenencia criterioDePertenencia;
  private List<Fuente> fuentes;
  private List<Hecho> hechos;

  public Coleccion(String titulo) {
    this.titulo = titulo;
    this.descripcion = "";
    this.criterioDePertenencia = null;
    this.fuentes = new ArrayList<>();
    this.hechos = new ArrayList<>();
  }

  public List<Hecho> filtrarPor(Filtro ... filtros) {
    return this.hechos.stream()
        .filter(hecho -> Arrays.stream(filtros)
            .allMatch(filtro -> filtro.cumpleFiltro(hecho)))
        .distinct()
        .collect(Collectors.toList());
  }

  public void agregarHechosDeFuente() {
    this.fuentes.forEach(fuente -> fuente.importarHechos()
        .forEach(hecho -> this.agregarHecho(hecho)));
  }

  //Agrega el hecho a la coleccion SOLO SI CUMPLE EL CRITERIO y no esta eliminado
  public void agregarHecho(Hecho hecho) {
    if (!hecho.getEstaEliminado()) {
      if (this.criterioDePertenencia == null || this.criterioDePertenencia.cumpleCriterio(hecho)) {
        this.hechos.add(hecho);
      }
    }
    else{
      System.out.println("No se puede agregar el hecho, está eliminado");
    }
  }

  public void agregarFuente(Fuente fuente) {
    this.fuentes.add(fuente);
  }

  public void revalidarPorCriterio() {
    this.hechos.removeIf(hecho -> !criterioDePertenencia.cumpleCriterio(hecho));
  }

  //Para un print
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Colección: ").append(titulo).append("\n");
    sb.append("Descripción: ").append(descripcion).append("\n");
    sb.append("Fuentes: ").append(fuentes).append("\n");
    sb.append("Cantidad de hechos: ").append(hechos.size()).append("\n");

//    junto a la info de la coleccion imprime la lista completa de hechos
//    sb.append("Hechos:\n");
//    for (Hecho hecho : listaDeHechos) {
//      sb.append("- ").append(hecho).append("\n");
//    }

    return sb.toString();
  }
}