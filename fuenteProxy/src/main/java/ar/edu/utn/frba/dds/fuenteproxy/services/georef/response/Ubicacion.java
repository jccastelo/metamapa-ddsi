package ar.edu.utn.frba.dds.fuenteproxy.services.georef.response;

import ar.edu.utn.frba.dds.fuenteproxy.services.georef.response.Municipio;
import ar.edu.utn.frba.dds.fuenteproxy.services.georef.response.Provincia;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Ubicacion {
  private Provincia provincia;
  private Municipio municipio;
}
