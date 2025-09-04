package ar.edu.utn.frba.dds.fuenteestatica.models.repositories;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.estrategiasFuenteEstatica.Archivo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IArchivoRepository extends JpaRepository<Archivo, String> {

}
