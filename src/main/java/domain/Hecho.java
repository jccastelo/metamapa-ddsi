package domain;

import domain.contenidoMultimedia.ContenidoMultimedia;
import domain.origen.Origen;
import domain.ubicacion.Ubicacion;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Hecho {
  private String titulo;
  private String descripcion;
  private List<Categoria> categorias;
  private ContenidoMultimedia contenidoMultimedia;
  private Ubicacion ubicacion;
  private LocalDate fechaAcontecimiento;
  private LocalDate fechaDeCarga;
  private Origen origen;
  private Boolean estaEliminado;
  private Contribuyente contribuyenteQueLoCargo;

  public Hecho(String titulo, Ubicacion ubicacion, LocalDate fechaAcontecimiento, Origen origen) {
    this.titulo = titulo;
    this.descripcion = "";
    this.categorias = new ArrayList<Categoria>();
    this.contenidoMultimedia = null;
    this.ubicacion = ubicacion;
    this.fechaAcontecimiento = fechaAcontecimiento;
    this.fechaDeCarga = LocalDate.now();
    this.origen = origen;
    this.estaEliminado = false;
    this.contribuyenteQueLoCargo = null; //TODO: ver como resolver lo del contribuyente
  }

  // SEGUNDO CONSTRUCTOR para la carga manual. NECESITO LA DESCRIPCION y CATEGORIA, LATITUD y LONGITUD
  public Hecho(String titulo, String descripcion, String categoria, Double latitud, Double longitud, LocalDate fechaAcontecimiento, Origen origen) {
    this.titulo = titulo;
    this.descripcion = descripcion;
    this.categorias = List.of(new Categoria(categoria));
    this.contenidoMultimedia = null;
    this.ubicacion = new Ubicacion(latitud, longitud);
    this.fechaAcontecimiento = fechaAcontecimiento;
    this.fechaDeCarga = LocalDate.now();
    this.origen = origen;
    this.estaEliminado = false;
    this.contribuyenteQueLoCargo = null; //TODO: ver como resolver lo del contribuyente
  }


  public boolean contieneTexto(String texto) {
    return titulo.toLowerCase().contains(texto.toLowerCase()) ||
          descripcion.toLowerCase().contains(texto.toLowerCase());
  }

  public void agregarCategoria(Categoria categoria) {
    this.categorias.add(categoria);
  }




  //Para un print
  @Override
  public String toString() {
    return "Hecho { \n\t" +
        "titulo = '" + titulo + "\n\t" +
        "categorias = " + categorias + "\n\t" +
        "ubicacion = " + ubicacion + "\n\t" +
        "fecha = " + fechaAcontecimiento + "\n\t" +
        "origen = " + origen + "\n" +
        "}\n";
  }
}
