package domain;

import domain.criteriosPertenencia.CriterioDePertenencia;
import domain.filtrosDeBusqueda.Filtro;
import domain.fuentes.Fuente;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Coleccion {

  private String titulo;
  private String descripcion;
  private List<CriterioDePertenencia> criteriosDePertenencia;
  private List<Fuente> listaDeFuentes;
  private List<Hecho> listaDeHechos;
  private List<Hecho> filtrarPor(List<Filtro> listaDeFiltros){
    //TODO
    return null;
  }




  //Para un print
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Colección: ").append(titulo).append("\n");
    sb.append("Descripción: ").append(descripcion).append("\n");
    sb.append("Fuentes: ").append(listaDeFuentes).append("\n");
    sb.append("Cantidad de hechos: ").append(listaDeHechos.size()).append("\n");

//    junto a la info de la coleccion imprime la lista completa de hechos
//    sb.append("Hechos:\n");
//    for (Hecho hecho : listaDeHechos) {
//      sb.append("- ").append(hecho).append("\n");
//    }

    return sb.toString();
  }
}
