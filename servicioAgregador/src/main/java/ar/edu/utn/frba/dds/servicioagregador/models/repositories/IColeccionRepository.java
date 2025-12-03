package ar.edu.utn.frba.dds.servicioagregador.models.repositories;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface IColeccionRepository extends JpaRepository<Coleccion, String> {

  Coleccion findColeccionById(String id);

  List<Coleccion> findColeccionsByFuentesContains(List<Fuente> fuentes); //TODO ver k este bn

  List<Coleccion> findColeccionsByCriterioDePertenencia_FueModificado(Boolean criterioDePertenenciaFueModificado);

  List<Coleccion> findColeccionsByUltimaModificacionIsAfter(LocalDateTime fecha); // findUpdated

  void deleteColeccionById(String id);

  @Query("""
        SELECT c FROM Coleccion c ORDER BY c.cantidadDeHechos DESC
        """)
  List<Coleccion> findColeccionsByOrderByCantidadDeHechosDesc();
  
}
