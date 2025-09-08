package ar.edu.utn.frba.dds.fuenteproxy.models.repositories.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuenteRepository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class FuenteRepository /*implements IFuenteRepository*/ {
  private List<FuenteProxy> fuentesProxy =  new ArrayList<>();

  public FuenteProxy findByProxy(Proxy proxy) {
    return this.fuentesProxy.stream().filter(fuente -> fuente.getProxy().getNombre().equals(proxy.getNombre())).findFirst().orElse(null);
  }

 // @Override
  public FuenteProxy findByDireccion(String url) {
    return this.fuentesProxy.stream().filter(unaFuente -> unaFuente.getDireccionDeLaFuente().equals(url)).findFirst().orElse(null);
  }

  //@Override
  public FuenteProxy save(FuenteProxy fuente) {
    this.fuentesProxy.add(fuente);
    return fuente;
  }

  //@Override
  public void delete(FuenteProxy fuente) {
    fuentesProxy.remove(fuente);
  }

  //@Override
  public List<FuenteProxy> findAll() {
    return this.fuentesProxy;
  }
}
