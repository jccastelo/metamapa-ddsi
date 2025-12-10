package ar.edu.utn.frba.dds.fuentedinamica.models.repositories;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface IHechoRepository extends JpaRepository<Hecho, String>, JpaSpecificationExecutor<Hecho> {

  List<Hecho> findHechosByFechaDeCargaAfter(LocalDateTime fecha);

}
