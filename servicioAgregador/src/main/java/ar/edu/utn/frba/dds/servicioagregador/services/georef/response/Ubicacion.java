package ar.edu.utn.frba.dds.servicioagregador.services.georef.response;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Ubicacion {
  private Provincia provincia;
  private Municipio municipio;
}
