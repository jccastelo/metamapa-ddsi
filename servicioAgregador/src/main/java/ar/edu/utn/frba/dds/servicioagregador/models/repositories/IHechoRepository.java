package ar.edu.utn.frba.dds.servicioagregador.models.repositories;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IHechoRepository extends JpaRepository<Hecho, String> {

  Hecho findHechoById(String id);

  List<Hecho> findHechosByUbicacion_ProvinciaIsNull();

  List<Hecho> findTop3ByOrderByFechaAcontecimientoDesc();

  List<Hecho> findTop3ByOrderByFechaDeCargaDesc();
}
