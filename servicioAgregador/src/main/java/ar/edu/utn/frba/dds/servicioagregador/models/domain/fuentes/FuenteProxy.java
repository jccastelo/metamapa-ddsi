package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteProxyAdapter;
import lombok.Data;
import java.util.List;

@Data
public class FuenteProxy implements Fuente {
  private String id;
  private String tipo;
  private Proxy proxy;
  private FuenteProxyAdapter adapter;

  public FuenteProxy(FuenteProxyAdapter adapter) {
    this.tipo = "proxy";
    this.adapter = adapter;
  }

  public FuenteProxy(Proxy proxy, FuenteProxyAdapter adapter) {
    this.tipo = "proxy";
    this.proxy = proxy;
    this.adapter = adapter;
  }

  @Override
  public String getId() {
    return this.id;
  }

  @Override
  public List<Hecho> importarHechos() {
    return this.adapter.importarHechos(this.proxy, this);
  }

  @Override
  public List<Hecho> importarHechosRecientes() {
    return List.of();
  }

  @Override
  public void eliminarHecho(Hecho hecho) {
    this.adapter.eliminarHecho(hecho);
  }
}
