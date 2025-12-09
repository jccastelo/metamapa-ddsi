package ar.edu.utn.frba.dds.fuenteestatica.services.georef.request;

import ar.edu.utn.frba.dds.fuenteestatica.services.georef.request.Coordenada;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class CoordenadasRequest {
  @JsonProperty("ubicaciones")
  private List<Coordenada> ubicaciones;

  public CoordenadasRequest(List<Coordenada> ubicaciones) {
    this.ubicaciones = ubicaciones;
  }
}
