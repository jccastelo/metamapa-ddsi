package ar.edu.utn.frba.dds.fuenteestatica.models.domain;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.estrategiasFuenteEstatica.Archivo;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.ubicacion.Ubicacion;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "hecho")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Hecho {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private String id;

  @Column(nullable = false, name = "titulo")
  private String titulo;

  @Column(nullable = false, name = "descripcion")
  private String descripcion;

  @ManyToMany(fetch = FetchType.LAZY) //TODO revisar si está bien (?
  private List<Categoria> categorias;

  @ManyToOne(fetch = FetchType.LAZY)
  private Ubicacion ubicacion;

  @Column(nullable = false, name = "fechaAcontecimiento")
  private LocalDateTime fechaAcontecimiento;

  @Column(nullable = false, name = "fechaDeCarga")
  private LocalDateTime fechaDeCarga;

  @Enumerated(EnumType.STRING)
  @Column(name = "origen")
  private Origen origen;

  @Column(name = "estaEliminado")
  private Boolean estaEliminado;

  @ManyToMany(fetch = FetchType.LAZY)
  private List<Etiqueta> etiquetas;

  @ManyToOne(fetch = FetchType.LAZY)
  private Archivo archivoOrigen;

  public Hecho(String id, String titulo) {
    this.id = id;
    this.titulo = titulo;
    this.categorias = new ArrayList<>();
    this.fechaDeCarga = LocalDateTime.now();
    this.estaEliminado = false;
    this.etiquetas = new ArrayList<>();
  }

  public Hecho(String titulo) {
    this.titulo = titulo;
    this.categorias = new ArrayList<>();
    this.fechaDeCarga = LocalDateTime.now();
    this.estaEliminado = false;
    this.etiquetas = new ArrayList<>();
  }


  public boolean contieneTexto(String texto) {
    return titulo.toLowerCase().contains(texto.toLowerCase())
        || descripcion.toLowerCase().contains(texto.toLowerCase());
  }


  public void agregarCategoria(Categoria categoria) {
    if (!this.categorias.contains(categoria)) {
      this.categorias.add(categoria);
    }
  }

  public void agregarEtiqueta(Etiqueta etiqueta) {
    if (!this.etiquetas.contains(etiqueta)) {
      this.etiquetas.add(etiqueta);
    }
  }


  //Para un print
  @Override
  public String toString() {
    return "Hecho { \n\t"
        + "titulo = '" + titulo + "\n\t"
        + "categorias = " + categorias.stream().map(Categoria::getNombre).toList() + "\n\t"
        + "ubicacion = " + ubicacion + "\n\t"
        + "fecha = " + fechaAcontecimiento + "\n\t"
        + "origen = " + origen + "\n\t"
        + "etiquetas = " + etiquetas + "\n}"
        + "}\n";
  }
}
