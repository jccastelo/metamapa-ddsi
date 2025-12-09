package ar.edu.utn.frba.dds.fuenteestatica.models.repositories;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface IHechoRepository extends JpaRepository<Hecho, String>, JpaSpecificationExecutor<Hecho> {

  List<Hecho> findHechosByArchivoOrigen_Id(String archivoOrigenId);

  List<Hecho> findHechosByFechaDeCargaAfter(LocalDateTime fechaAcontecimiento);

  List<Hecho> findHechosByUbicacion_ProvinciaIsNull();

}
