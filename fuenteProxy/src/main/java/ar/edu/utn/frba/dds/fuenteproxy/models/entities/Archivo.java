package ar.edu.utn.frba.dds.fuenteproxy.models.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter@AllArgsConstructor
public class Archivo {
  private String nombre;
  private Integer tamanioEnBytes;
}
