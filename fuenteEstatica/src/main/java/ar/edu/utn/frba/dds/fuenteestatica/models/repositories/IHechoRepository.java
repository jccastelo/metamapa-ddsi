package ar.edu.utn.frba.dds.fuenteestatica.models.repositories;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface IHechoRepository extends JpaRepository<Hecho, String> {
}
