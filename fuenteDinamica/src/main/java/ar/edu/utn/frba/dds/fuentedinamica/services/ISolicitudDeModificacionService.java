package ar.edu.utn.frba.dds.fuentedinamica.services;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Administrador;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.HechoSnapshot;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.PosibleEstado;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.SolicitudDeModificacion;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.EstadoRevisionDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input.SolicitudDeModificacionInputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.SolicitudDeModificacionOutputDTO;

import java.util.List;

public interface ISolicitudDeModificacionService {
  SolicitudDeModificacionOutputDTO crearSolicitud(SolicitudDeModificacionInputDTO solicitudDto);
  List<SolicitudDeModificacionOutputDTO> obtenerSolicitudes();
  List<SolicitudDeModificacionOutputDTO> filtrarPorEstado(PosibleEstado estado);
  SolicitudDeModificacionOutputDTO buscarPorId(String id);
  List<EstadoRevisionDto> obtenerEstadosRevision(String idSolicitud);
  void aceptarSolicitud(String id, Administrador admin);
  void aceptarConSugerencia(String id, Administrador admin, String comentario);
  void rechazarSolicitud(String id, Administrador admin);
  List<HechoOutputDTO> obtenerHechos();
  List<SolicitudDeModificacionOutputDTO> obtenerSolicitudesPendientes();
}
