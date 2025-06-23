package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.headers;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.headers.authorization.ITipoToken;

public class Authorization {
  private ITipoToken tipoToken;
  private String valor;

  public Authorization(ITipoToken tipoDeAutorizacion, String valorDeAutorizacion){
    this.tipoToken = tipoDeAutorizacion;
    this.valor = valorDeAutorizacion;
  }
  public String obtenerAutorizacion(){
    if (tipoToken == null || valor == null){
      throw new NullPointerException("Las credenciales de autorizacion no fueron cargadas correctamente");
    }
    return tipoToken.obtenerTipoToken() + " " + valor;
  }
}
