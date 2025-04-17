package domain;

import domain.contenidoMultimedia.ContenidoMultimedia;
import domain.origen.Origen;
import domain.ubicacion.Ubicacion;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class Hecho {
  private String titulo;
  private String descripcion;
  private List<Categoria> categorias;
  private ContenidoMultimedia contenidoMultimedia;
  private Ubicacion ubicacion;
  private List<Categoria> categoriasDelHecho;
  private LocalDateTime fechaAcontecimiento;
  private LocalDateTime fechaDeCarga;
  private Origen origenDelHecho;
  private Boolean estaEliminado;
  private Contribuyente contribuyenteQueLoCargo;


  public boolean contieneTexto(String texto) {
    return titulo.toLowerCase().contains(texto.toLowerCase()) ||
        descripcion.toLowerCase().contains(texto.toLowerCase());
  }


}
