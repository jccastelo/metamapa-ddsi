package ar.edu.utn.frba.dds.fuenteproxy.models.repositories;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface IHechoRepository extends JpaRepository<Hecho, String>, JpaSpecificationExecutor<Hecho> {

  //Hecho findById(String id);

  List<Hecho> findAllByTitulo(String titulo);

  List<Hecho> findByProxy(Proxy proxy);
  Hecho findHechoByProxyAndIdExterna(Proxy proxy, String idExterna);
  Hecho save(Hecho hecho);

  void delete(Hecho hecho);

  List<Hecho> findAll();

  List<Hecho> findHechosByUbicacion_ProvinciaIsNull();
}
