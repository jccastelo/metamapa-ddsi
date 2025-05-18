package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Archivo {
  private String nombre;
  private Integer tamanioEnBytes;
}
