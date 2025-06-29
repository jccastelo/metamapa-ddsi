package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.headers;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.headers.authorization.ITipoToken;

public class Authorization {
  private ITipoToken tipoToken; //Puede ser otro String* leer abajo
  private String valor;

  public Authorization(ITipoToken tipoDeAutorizacion, String valorDeAutorizacion){
    this.tipoToken = tipoDeAutorizacion;
    this.valor = valorDeAutorizacion;
  }
  public String obtenerAutorizacion(){
    if (tipoToken == null || valor == null){
      throw new NullPointerException("Las credenciales de autorizacion no fueron cargadas correctamente");
    }
    //*Por ejemplo tipoToken = "Bearer" sin comportamineto ni interfaz, pq no es correcto una interfaz sin comportamiento exclusivo
    return tipoToken.obtenerTipoToken() + " " + valor;
  }
}
