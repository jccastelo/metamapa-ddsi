package ar.edu.utn.frba.dds.servicioagregador.models.repositories;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Archivo;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteDinamica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteEstatica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Proxy;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IFuenteRepository extends JpaRepository<Fuente, String> {

  Optional<FuenteEstatica> findByArchivo(Archivo archivo);

  Optional<FuenteDinamica> findFuenteByTipo(String tipo);

  Optional<FuenteProxy> findByProxy(Proxy proxy);
}
