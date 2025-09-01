package ar.edu.utn.frba.dds.servicioestadisticas.models.domain;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.ubicacion.Ubicacion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Hecho {
  private String id;
  private String titulo;
  private String descripcion;
  private List<Categoria> categorias;
  private Ubicacion ubicacion;
  private LocalDateTime fechaAcontecimiento;
  private LocalDateTime fechaDeCarga;
  private Boolean estaEliminado;

  public Hecho(String titulo) {
    this.titulo = titulo;
    this.categorias = new ArrayList<>();
    this.fechaDeCarga = LocalDateTime.now();
    this.estaEliminado = false;
  }


  public boolean contieneTexto(String texto) {
    return titulo.toLowerCase().contains(texto.toLowerCase())
        || descripcion.toLowerCase().contains(texto.toLowerCase());
  }

  public boolean esIgualA(Hecho otroHecho) {
    return this.getTitulo().equalsIgnoreCase(otroHecho.getTitulo())
        && this.getDescripcion().equalsIgnoreCase(otroHecho.getDescripcion())
        && this.getFechaAcontecimiento().equals(otroHecho.getFechaAcontecimiento())
        && this.getUbicacion().esIgualA(otroHecho.getUbicacion());
  }

}
