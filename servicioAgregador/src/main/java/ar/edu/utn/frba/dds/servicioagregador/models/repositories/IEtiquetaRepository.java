package ar.edu.utn.frba.dds.servicioagregador.models.repositories;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Etiqueta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IEtiquetaRepository extends JpaRepository<Etiqueta, String> {

  Etiqueta findEtiquetaById(String etiquetaId);
}
