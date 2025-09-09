package ar.edu.utn.frba.dds.servicioestadisticas.models.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class SolicitudEliminacion {
  private String id;
  private Boolean esSpam;

  public Boolean esSpam() {
    return esSpam;
  }

}
