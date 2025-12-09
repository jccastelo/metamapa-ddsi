package ar.edu.utn.frba.dds.fuenteestatica.services.georef.response;

import ar.edu.utn.frba.dds.fuenteestatica.services.georef.response.Municipio;
import ar.edu.utn.frba.dds.fuenteestatica.services.georef.response.Provincia;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Ubicacion {
  private Provincia provincia;
  private Municipio municipio;
}
