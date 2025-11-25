package ar.edu.utn.frba.dds.fuenteproxy.models.repositories;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IHechoRepository extends JpaRepository<Hecho, String> {

  //Hecho findById(String id);

  List<Hecho> findAllByTitulo(String titulo);

  List<Hecho> findByProxy(Proxy proxy);
  Hecho findHechoByProxyAndIdExterna(String proxy, String idExterna);
  Hecho save(Hecho hecho);

  void delete(Hecho hecho);

  List<Hecho> findAll();
}
