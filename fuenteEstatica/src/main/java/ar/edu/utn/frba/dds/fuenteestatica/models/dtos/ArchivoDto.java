package ar.edu.utn.frba.dds.fuenteestatica.models.dtos;

import lombok.Data;

@Data
public class ArchivoDto {
  private String id;
  private String nombre;
  private Integer tamanioEnBytes;
}
