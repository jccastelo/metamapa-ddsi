package ar.edu.utn.frba.dds.servicioagregador.models.dtos;

import lombok.Data;

@Data
public class FuenteDTO {
  private String id;
  private String tipo;
  private ArchivoDto archivo;
  private ProxyDto proxy;
}
