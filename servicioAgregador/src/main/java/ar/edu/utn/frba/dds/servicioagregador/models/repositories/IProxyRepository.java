package ar.edu.utn.frba.dds.servicioagregador.models.repositories;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Proxy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProxyRepository extends JpaRepository<Proxy, String> {
  Proxy findProxyById(String id);
}
