package ar.edu.utn.frba.dds.servicioagregador.models.repositories;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.solicitudes.EstadoSolicitud;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.solicitudes.SolicitudEliminacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ISolicitudRepository extends JpaRepository<SolicitudEliminacion, String> {

  SolicitudEliminacion findSolicitudById(String id);
}

