package domain;

import domain.contenidoMultimedia.ContenidoMultimedia;
import domain.origen.Origen;

import java.time.LocalDateTime;
import java.util.List;

public class Hecho {
  private String titulo;
  private String descripcion;
  private List<Categoria> categorias;
  private ContenidoMultimedia contenidoMultimedia;
  private List<Categoria> categoriasDelHecho;
  private LocalDateTime fechaAcontecimiento;
  private LocalDateTime fechaDeCarga;
  private Origen origenDelHecho;
  private Boolean estaEliminado;
  private Contribuyente contribuyenteQueLoCargo;

}
