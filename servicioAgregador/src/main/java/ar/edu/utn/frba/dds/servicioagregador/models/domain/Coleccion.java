package ar.edu.utn.frba.dds.servicioagregador.models.domain;

import ar.edu.utn.frba.dds.servicioagregador.converters.AlgoritmoDeConsensoConverter;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso.IAlgoritmoDeConsenso;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.CriterioDePertenencia;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.exceptions.HechoEliminadoException;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.CriterioFuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.modoDeNavegacion.ModoDeNavegacion;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Entity
@Table(name = "coleccion")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Coleccion {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "titulo", nullable = false)
  private String titulo;

  @Column(name = "descripcion", columnDefinition = "text")
  private String descripcion;

  @OneToOne(cascade = CascadeType.ALL)
  @JoinColumn(name = "criterio_de_pertenencia_id")
  private CriterioDePertenencia criterioDePertenencia;

  @ManyToMany
  @JoinTable(
      name = "coleccion_fuente",
      joinColumns = @JoinColumn(name = "coleccion_id"),
      inverseJoinColumns = @JoinColumn(name = "fuente_id")
  )
  private List<Fuente> fuentes;

  @ManyToMany
  @JoinTable(
      name = "coleccion_hecho",
      joinColumns = @JoinColumn(name = "coleccion_id"),
      inverseJoinColumns = @JoinColumn(name = "hecho_id")
  )
  private List<Hecho> hechos;

  @Convert(converter = AlgoritmoDeConsensoConverter.class)
  @Column(name = "algoritmo_de_consenso")
  private IAlgoritmoDeConsenso algoritmoDeConsenso;

  @ManyToMany(cascade = {CascadeType.MERGE, CascadeType.PERSIST})
  @JoinTable(
      name = "coleccion_hecho_consensuado",
      joinColumns = @JoinColumn(name = "coleccion_id"),
      inverseJoinColumns = @JoinColumn(name = "hecho_id")
  )
  private List<Hecho> hechosConsensuados;

  @Column(name = "ultima_modificacion")
  private LocalDateTime ultimaModificacion;

  @Column(name = "cantidad_de_hechos")
  private Integer cantidadDeHechos;  // lo normalizamos para no calcularlo siempre

  public Coleccion(String titulo) {
    this.titulo = titulo;
    this.descripcion = "";
    this.criterioDePertenencia = null;
    this.fuentes = new ArrayList<>();
    this.hechos = new ArrayList<>();
    this.hechosConsensuados = new ArrayList<>();
    this.ultimaModificacion = LocalDateTime.now();
  }

  public void agregarHechosDeFuente() {
    this.fuentes
        .stream()
        .filter(f -> !this.esFuenteMetamapa(f))
        .forEach(fuente -> fuente
          .importarHechos(this.criterioDePertenencia.armarCriterioFuente())
          .forEach(hecho -> {
            try {
              this.agregarHecho(hecho);
            } catch (HechoEliminadoException e) {
              System.out.println("El hecho " + hecho.getTitulo() + " no fue agregado ya que está eliminado");
            }
          }));
  }

  public void recargarHechos() {
    this.limpiarHechos();
    this.agregarHechosDeFuente();
    this.actualizarCantidadDeHechos();
  }

  //Agrega el hecho a la coleccion SOLO SI CUMPLE EL CRITERIO y no esta eliminado
  public void agregarHecho(Hecho hecho) {
    if (hecho.getEstaEliminado()) {
      throw new HechoEliminadoException();
    }
    this.hechos.add(hecho);
  }

  public void agregarHechoRefresco(Hecho hecho) {
    if (hecho.getEstaEliminado()) {
      throw new HechoEliminadoException();
    }
    if (this.criterioDePertenencia == null || this.criterioDePertenencia.cumpleCriterios(hecho)) {
      this.hechos.add(hecho);
    }
  }

  public void agregarFuente(Fuente fuente) {
    if (!this.fuentes.contains(fuente)) {
      this.fuentes.add(fuente);
    }
  }

  public void revalidarPorCriterio() {
    if  (this.criterioDePertenencia != null && this.criterioDePertenencia.getFueModificado()) {
      this.limpiarHechos();
      this.agregarHechosDeFuente();
      this.criterioDePertenencia.setFueModificado(false);
    }
  }

  public List<Hecho> getHechos() {
    List<Hecho> hechos = this.hechos
        .stream()
        .filter(hecho -> !hecho.getEstaEliminado())
        .collect(Collectors.toList());

    var fuentesMetamapa = this.fuentes
        .stream()
        .filter(this::esFuenteMetamapa)
        .toList();

    if (!fuentesMetamapa.isEmpty()) {
      List<Hecho> hechosExternos = fuentesMetamapa
          .stream()
          .flatMap(f -> f.importarHechos(this.criterioDePertenencia.armarCriterioFuente()).stream())
          .toList();

      if (this.criterioDePertenencia != null) {
        hechosExternos = hechosExternos
            .stream()
            .filter(hecho -> this.criterioDePertenencia.cumpleCriterios(hecho))
            .toList();
      }

      hechos.addAll(hechosExternos);
    }

    return hechos;
  }

  public List<Hecho> getHechosInternos() {
    return this.hechos;
  }

  public List<Hecho> obtenerHechos(ModoDeNavegacion modoDeNavegacion) {
    if (modoDeNavegacion == null) {
      return this.getHechos();
    }
    if (modoDeNavegacion == ModoDeNavegacion.CURADA) {
      if (this.algoritmoDeConsenso != null) {
        return this.hechosConsensuados;
      } else {
        return this.getHechos();
      }
    }
    return this.getHechos();
  }

  public List<Hecho> getHechosConsensuados() {
    if (this.hechosConsensuados == null) {
      this.hechosConsensuados = new ArrayList<>();
    }
    return this.hechosConsensuados;
  }

  public List<Hecho> consensuarHechos() {
    this.limpiarHechosConsensuados();
    if (algoritmoDeConsenso != null) {
      List<Hecho> hechosConsensuados = this.algoritmoDeConsenso.consensuarListaDeHechos(this);
      this.hechosConsensuados.addAll(hechosConsensuados);
      return hechosConsensuados;
    }
    return this.hechosConsensuados;
  }

  private void limpiarHechos() {
    this.hechos.clear();
  }

  private void limpiarHechosConsensuados() {
    if (this.hechosConsensuados == null) {
      this.hechosConsensuados = new ArrayList<>();
    } else {
      this.hechosConsensuados.clear();
    }
  }

  public void actualizarUltimaModificacion() {
    this.ultimaModificacion = LocalDateTime.now();
  }

  public void actualizarCantidadDeHechos() {
    this.cantidadDeHechos = this.getHechos().size();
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

  private Boolean esFuenteMetamapa(Fuente fuente) {
    Boolean esMetamapa = false;
    if (fuente.getTipo().equals("proxy")) {
      esMetamapa = ((FuenteProxy) fuente).getProxy().getNombre().equals("metamapa");
    }
    return esMetamapa;
  }
}