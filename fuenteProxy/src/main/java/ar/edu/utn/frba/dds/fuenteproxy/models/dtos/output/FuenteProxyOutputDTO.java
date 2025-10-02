package ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaDesastresNaturales;
import lombok.Data;

@Data
public class FuenteProxyOutputDTO {
  private String id;
  private String fuenteProxyUrl;
  private String accessToken;
  public FuenteProxyOutputDTO(FuenteProxy fuenteProxy) {
    this.id = fuenteProxy.getId();
    this.fuenteProxyUrl = fuenteProxy.getDireccionDeLaFuente();
    EstrategiaImportacionProxy estrategia = fuenteProxy.getEstrategia();
    if(estrategia instanceof EstrategiaDesastresNaturales){
      this.accessToken = ((EstrategiaDesastresNaturales) estrategia).getAccessTokenString();
    }
  }
}
