package ar.edu.utn.frba.dds.fuenteproxy.models.repositories;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;

import java.util.List;

public interface IHechoRepository {

  Hecho findById(String id);

  List<Hecho> findAllByTitulo(String titulo);

  List<Hecho> findByProxy(Proxy proxy);

  Hecho save(Hecho hecho);

  void delete(Hecho hecho);

  List<Hecho> findAll();
}
