package domain.filtrosDeBusqueda;

import domain.Categoria;
import domain.Etiqueta;
import domain.Hecho;
import domain.origen.Origen;
import domain.ubicacion.Ubicacion;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Setter
public class Filtro {
  private String titulo;
  private String descripcion;
  private List<Categoria> categorias;
  private Ubicacion ubicacion;
  private LocalDate fechaAcontecimiento;
  private LocalDate fechaDeCarga;
  private Origen origen;
  private List<Etiqueta> etiquetas;

  public Filtro() {
    this.titulo = null;
    this.descripcion = null;
    this.categorias = new ArrayList<>();
    this.ubicacion = null;
    this.fechaAcontecimiento = null;
    this.fechaDeCarga = null;
    this.origen = null;
    this.etiquetas = new ArrayList<>();
  }

  public boolean cumpleFiltro(Hecho hecho) {
    if (this.titulo != null && !this.titulo.equals(hecho.getTitulo())) {
      return false;
    }
    if (this.descripcion != null && !this.descripcion.equals(hecho.getDescripcion())) {
      return false;
    }
    if (!this.categorias.isEmpty() && !hecho.getCategorias().containsAll(this.categorias)) {
      return false;
    }
    if (this.ubicacion != null && !this.ubicacion.equals(hecho.getUbicacion())) {
      return false;
    }
    if (this.fechaAcontecimiento != null && !this.fechaAcontecimiento.equals(hecho.getFechaAcontecimiento())) {
      return false;
    }
    if (this.fechaDeCarga != null && !this.fechaDeCarga.equals(hecho.getFechaDeCarga())) {
      return false;
    }
    if (this.origen != null && !this.origen.equals(hecho.getOrigen())) {
      return false;
    }
    if (!this.etiquetas.isEmpty() && !hecho.getEtiquetas().containsAll(this.etiquetas)) {
      return false;
    }
    return true;
  }

  public void agregarCategoria(Categoria categoria) {
    this.categorias.add(categoria);
  }

  public void agregarEtiqueta(Etiqueta etiqueta) {
    this.etiquetas.add(etiqueta);
  }

}
