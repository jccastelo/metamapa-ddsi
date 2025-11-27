package ar.edu.utn.frba.dds.fuenteproxy.models.repositories;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IFuenteRepository  extends JpaRepository<FuenteProxy, String> {

  Optional<FuenteProxy> findByProxy(Proxy proxy);
  Optional<FuenteProxy> findByProxyId(String proxyId);
  Optional<FuenteProxy> findById(String id);
  FuenteProxy findByDireccionDelaFuente(String url);

  FuenteProxy save(FuenteProxy fuente);

  void delete(FuenteProxy fuente);
  List<FuenteProxy> findAll();
}
