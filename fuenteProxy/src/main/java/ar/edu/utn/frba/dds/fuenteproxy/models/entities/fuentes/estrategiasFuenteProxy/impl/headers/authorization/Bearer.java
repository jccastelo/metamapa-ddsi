package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.headers.authorization;

public class Bearer implements ITipoToken{
  @Override
  public String obtenerTipoToken() {
    return "Bearer";
  }
}
