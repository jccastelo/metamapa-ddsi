package ar.edu.utn.frba.dds.servicioestadisticas.models.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


//TODO -> supongo que vamos a tener que persistir al menos las id de las colecciones y estos campos tranqui. Hechos no creo
@Getter
@Setter
public class Coleccion {
  private String id;
  private String titulo;
  private String descripcion;
  private List<Hecho> hechos;

  public Coleccion(String titulo) {
    this.titulo = titulo;
    this.descripcion = "";
    this.hechos = new ArrayList<>();
  }

  public List<Hecho> getHechos() {
    return this.hechos
        .stream()
        .filter(hecho -> !hecho.getEstaEliminado())
        .collect(Collectors.toList());
  }

  private void limpiarHechos() {
    this.hechos.clear();
  }

}