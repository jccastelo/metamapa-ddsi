package ar.edu.utn.frba.dds.servicioagregador.services.georef.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Coordenada {
  @JsonProperty("lat")
  private Double lat;
  @JsonProperty("lon")
  private Double lon;

  public Coordenada(Double lat, Double lon) {
    this.lat = lat;
    this.lon = lon;
  }
}
