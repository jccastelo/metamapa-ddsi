package ar.edu.utn.frba.dds.servicioagregador.models.repositories;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Etiqueta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IEtiquetaRepository extends JpaRepository<Etiqueta, String> {

  Etiqueta findEtiquetaById(String etiquetaId);
  @Query("SELECT DISTINCT e.titulo " +
      "FROM Coleccion c " +
      "JOIN c.hechos h " +
      "JOIN h.etiquetas e " +
      "WHERE c.id = :idColeccion")
  List<String> obtenerEtiquetasPorColeccion(@Param("idColeccion") String idColeccion);
}
