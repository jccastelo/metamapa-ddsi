package ar.edu.utn.frba.dds.fuentedinamica.models.repositories;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.PosibleEstado;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.SolicitudDeModificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISolicitudDeModificacionRepository extends JpaRepository<SolicitudDeModificacion, String> {

  @Query("""
SELECT s
FROM SolicitudDeModificacion s
JOIN s.estadosRevision e
WHERE e.estadoRevision = :estado
AND NOT EXISTS (
    SELECT 1
    FROM s.estadosRevision e2
    WHERE e2.fechaDeRevision > e.fechaDeRevision
)
""")
  List<SolicitudDeModificacion> findByUltimoEstado(@Param("estado") PosibleEstado estado);

}
