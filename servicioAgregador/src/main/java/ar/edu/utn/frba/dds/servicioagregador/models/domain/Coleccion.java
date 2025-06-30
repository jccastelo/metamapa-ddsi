package ar.edu.utn.frba.dds.servicioagregador.models.domain;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso.IAlgoritmoDeConsenso;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.CriterioDePertenencia;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.exceptions.HechoEliminadoException;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.modoDeNavegacion.ModoDeNavegacion;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
public class Coleccion {
  private String id;
  private String titulo;
  private String descripcion;
  private CriterioDePertenencia criterioDePertenencia;
  private List<Fuente> fuentes;
  private List<Hecho> hechos;

  private IAlgoritmoDeConsenso algoritmoDeConsenso;
  private List<Hecho> hechosConsensuados;

  private LocalDateTime ultimaModificacion;

  public Coleccion(String titulo) {
    this.titulo = titulo;
    this.descripcion = "";
    this.criterioDePertenencia = null;
    this.fuentes = new ArrayList<>();
    this.hechos = new ArrayList<>();
    this.ultimaModificacion = LocalDateTime.now();
  }

  public void agregarHechosDeFuente() {
    this.fuentes
        .forEach(fuente -> fuente
          .importarHechos()
          .forEach(hecho -> {
            try {
              this.agregarHecho(hecho);
            } catch (HechoEliminadoException e) {
              System.out.println("El hecho " + hecho.getTitulo() + " no fue agregado ya que está eliminado");
            }
          }));
  }

  //Agrega el hecho a la coleccion SOLO SI CUMPLE EL CRITERIO y no esta eliminado
  public void agregarHecho(Hecho hecho) {
    if (hecho.getEstaEliminado()) {
      throw new HechoEliminadoException();
    }
    if (this.criterioDePertenencia == null || this.criterioDePertenencia.cumpleCriterios(hecho)) {
      this.hechos.add(hecho);
    }

  }

  public void agregarFuente(Fuente fuente) {
    this.fuentes.add(fuente);
  }

  public void revalidarPorCriterio() {
    if  (this.criterioDePertenencia != null && this.criterioDePertenencia.getFueModificado()) {
      this.limpiarHechos();
      this.agregarHechosDeFuente();
      this.criterioDePertenencia.setFueModificado(false);
    }
  }

  public List<Hecho> getHechos() {
    return this.hechos
        .stream()
        .filter(hecho -> !hecho.getEstaEliminado())
        .collect(Collectors.toList());
  }

  public List<Hecho> obtenerHechos(ModoDeNavegacion modoDeNavegacion) {
    if (modoDeNavegacion == null) {
      return this.hechos;
    }
    switch (modoDeNavegacion) {
      case IRRESTRICTA:
        return hechos;
      case CURADA:
        if (this.criterioDePertenencia != null) {
          return hechosConsensuados;
        } else {
          return hechos;
        }
      default: return hechos;
    }
  }

  public void consensuarHechos() {
    if (algoritmoDeConsenso != null) {
      this.hechosConsensuados = this.algoritmoDeConsenso.consensuarListaDeHechos(this);
    }
  }

  private void limpiarHechos() {
    this.hechos.clear();
  }

  public void actualizarUltimaModificacion() {
    this.ultimaModificacion = LocalDateTime.now();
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