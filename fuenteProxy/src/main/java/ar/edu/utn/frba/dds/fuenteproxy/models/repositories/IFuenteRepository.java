package ar.edu.utn.frba.dds.fuenteproxy.models.repositories;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;

import java.util.List;

public interface IFuenteRepository {

  FuenteProxy findByProxy(Proxy proxy);

  FuenteProxy findByDireccion(String url);

  FuenteProxy save(FuenteProxy fuente);

  void delete(FuenteProxy fuente);

  List<FuenteProxy> findAll();
}
