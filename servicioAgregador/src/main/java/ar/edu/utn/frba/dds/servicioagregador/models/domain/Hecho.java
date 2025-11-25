package ar.edu.utn.frba.dds.servicioagregador.models.domain;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia.ContenidoMultimedia;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Archivo;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Proxy;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.TipoFuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Ubicacion;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hecho")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Hecho {
  @Id
  private String id;

  @Column(name = "titulo", nullable = false)
  private String titulo;

  @Column(name = "descripcion", columnDefinition = "text")
  private String descripcion;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "categoria_id")
  private Categoria categoria;

  @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
  @JoinColumn(name = "hecho_id")
  private List<ContenidoMultimedia> contenidoMultimedia;

  @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  @JoinColumn(name = "ubicacion_id")
  private Ubicacion ubicacion;

  @Column(name = "fechaAcontecimiento")
  private LocalDateTime fechaAcontecimiento;

  @Column(name = "fechaDeCarga")
  private LocalDateTime fechaDeCarga;

  @Column(name = "estaEliminado")
  private Boolean estaEliminado;

  @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  @JoinTable(
      name = "hecho_etiqueta",
      joinColumns = @JoinColumn(name = "hecho_id"),
      inverseJoinColumns = @JoinColumn(name = "etiqueta_id")
  )
  private List<Etiqueta> etiquetas;

  @Enumerated(EnumType.STRING)
  @Column(name = "origen")
  private Origen origen;

  @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  @JoinColumn(name = "contribuyente_id")
  private Contribuyente contribuyente;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "archivo_id")
  private Archivo archivoOrigen; //todo doble

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "proxy_id")
  private Proxy proxy;

  @ManyToOne(fetch = FetchType.EAGER)
  private Fuente fuente;


  public Hecho(String titulo) {
    this.titulo = titulo;
    this.fechaDeCarga = LocalDateTime.now();
    this.estaEliminado = false;
    this.etiquetas = new ArrayList<>();
    this.contenidoMultimedia = new ArrayList<>();
  }


  public boolean contieneTexto(String texto) {
    return titulo.toLowerCase().contains(texto.toLowerCase())
        || descripcion.toLowerCase().contains(texto.toLowerCase());
  }

  public void agregarEtiqueta(Etiqueta etiqueta) {
    if (!this.etiquetas.contains(etiqueta)) {
      this.etiquetas.add(etiqueta);
    }
  }

  public void agregarContenidoMultimedia(ContenidoMultimedia contenidoMultimedia) {
    if (!this.contenidoMultimedia.contains(contenidoMultimedia)) {
      this.contenidoMultimedia.add(contenidoMultimedia);
    }
  }

  public boolean esIgualA(Hecho otroHecho) {
    Boolean descripcionesIguales = false;

    if ((this.getDescripcion() == null && otroHecho.getDescripcion() == null)
        || this.getDescripcion().equalsIgnoreCase(otroHecho.getDescripcion())) {
      descripcionesIguales = true;
    }

    return this.getTitulo().equalsIgnoreCase(otroHecho.getTitulo())
        && descripcionesIguales
        && this.getFechaAcontecimiento().equals(otroHecho.getFechaAcontecimiento())
        && this.getUbicacion().estaCercaDe(otroHecho.getUbicacion());
  }

  public boolean tieneCategoria() {
    return this.categoria != null;
  }

  //Para un print
  @Override
  public String toString() {
    return "Hecho { \n\t"
        + "titulo = '" + titulo + "\n\t"
        + "ubicacion = " + ubicacion + "\n\t"
        + "fecha = " + fechaAcontecimiento + "\n\t"
        + "origen = " + origen + "\n\t"
        + "etiquetas = " + etiquetas + "\n}"
        + "}\n";
  }


}
