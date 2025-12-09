package ar.edu.utn.frba.dds.fuenteproxy.services.georef.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UbicacionesResponse {
  private List<Resultado> resultados;
}
