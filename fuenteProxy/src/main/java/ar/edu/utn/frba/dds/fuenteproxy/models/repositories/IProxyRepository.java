package ar.edu.utn.frba.dds.fuenteproxy.models.repositories;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProxyRepository extends JpaRepository<Proxy, String> {
  Proxy findProxyById(String id);

  Proxy findProxyByNombre(String nombre);
}
