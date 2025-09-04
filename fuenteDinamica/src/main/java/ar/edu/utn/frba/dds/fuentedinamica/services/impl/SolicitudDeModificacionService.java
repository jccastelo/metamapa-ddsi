package ar.edu.utn.frba.dds.fuentedinamica.services.impl;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Administrador;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.exceptions.SolicitudNoEncontradaException;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.HechoSnapshot;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.PosibleEstado;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.SolicitudDeModificacion;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.SolicitudDeModificacionOutputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.ISolicitudDeModificacionRepository;
import ar.edu.utn.frba.dds.fuentedinamica.services.ISolicitudDeModificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SolicitudDeModificacionService implements ISolicitudDeModificacionService {

  @Autowired
  private ISolicitudDeModificacionRepository solicitudRepository;
  @Autowired
  private IHechoRepository hechoRepository;

  @Override
  public SolicitudDeModificacionOutputDTO crearSolicitud(Contribuyente solicitante, Hecho hechoARevisar, HechoSnapshot hechoModificado) {
    SolicitudDeModificacion solicitud = new SolicitudDeModificacion(solicitante, hechoARevisar, hechoModificado);
    this.solicitudRepository.save(solicitud);
    return solicitudDeModificacionOutputDTO(solicitud);
  }

  @Override
  public List<SolicitudDeModificacionOutputDTO> obtenerSolicitudes(){
    return this.solicitudRepository
        .findAll()
        .stream()
        .map(this::solicitudDeModificacionOutputDTO)
        .toList();
  }

  @Override
  public SolicitudDeModificacionOutputDTO buscarPorId(String id) {
    var solicitudOpt = this.solicitudRepository.findById(id);

    SolicitudDeModificacion solicitud = solicitudOpt.orElseThrow(() ->
        new RuntimeException("Solicitud no encontrada con id: " + id));
    return this.solicitudDeModificacionOutputDTO(solicitud);
  }

  @Override
  public List<SolicitudDeModificacionOutputDTO> filtrarPorEstado(PosibleEstado estado) {
    return solicitudRepository
        .findAll()
        .stream()
        .filter(solicitud -> solicitud.getEstadoRevisionActual() == estado)
        .map(this::solicitudDeModificacionOutputDTO)
        .collect(Collectors.toList()); //TODO HACERLO CON QUERY
  }

  @Override
  public void aceptarSolicitud(String id, Administrador administrador) {
    var solicitudOpt = this.solicitudRepository.findById(id);

    SolicitudDeModificacion solicitud = solicitudOpt.orElseThrow(() ->
        new RuntimeException("Solicitud no encontrada con id: " + id));

    if (solicitud == null) {
      throw new SolicitudNoEncontradaException();
    }
    solicitud.aceptarRevision(LocalDateTime.now(), administrador);
    solicitudRepository.save(solicitud);
    hechoRepository.save(solicitud.getHechoARevisar());
  }

  @Override
  public void aceptarConSugerencia(String id, Administrador administrador, String comentario) {
    var solicitudOpt = this.solicitudRepository.findById(id);

    SolicitudDeModificacion solicitud = solicitudOpt.orElseThrow(() ->
        new RuntimeException("Solicitud no encontrada con id: " + id));

    if (solicitud == null) {
      throw new SolicitudNoEncontradaException();
    }
    solicitud.aceptarConSugerencia(LocalDateTime.now(), administrador, comentario);
    solicitudRepository.save(solicitud);
    hechoRepository.save(solicitud.getHechoARevisar());
  }

  @Override
  public void rechazarSolicitud(String id, Administrador administrador) {
    var solicitudOpt = this.solicitudRepository.findById(id);

    SolicitudDeModificacion solicitud = solicitudOpt.orElseThrow(() ->
        new RuntimeException("Solicitud no encontrada con id: " + id));

    if (solicitud == null) {
      throw new SolicitudNoEncontradaException();
    }
    solicitud.rechazarRevision(LocalDateTime.now(), administrador);
    solicitudRepository.save(solicitud);
  }

  private SolicitudDeModificacionOutputDTO solicitudDeModificacionOutputDTO(SolicitudDeModificacion solicitud) {
    SolicitudDeModificacionOutputDTO solicitudDeModificacionOutputDTO= new SolicitudDeModificacionOutputDTO();
    solicitud.setId(solicitud.getId());
    solicitud.setHechoARevisar(solicitud.getHechoARevisar());
    solicitud.setHechoModificado(solicitud.getHechoModificado());
    solicitud.setFechaDeAlta(solicitud.getFechaDeAlta());
    solicitud.setEstadosRevision(solicitud.getEstadosRevision());
    //solicitud.setHistorialModificados(solicitud.getHistorialModificados());
    return solicitudDeModificacionOutputDTO;
  }

  private List<SolicitudDeModificacionOutputDTO> solicitudesToDto(List<SolicitudDeModificacion> solis) {
    return solis.stream().map(this::solicitudDeModificacionOutputDTO).collect(Collectors.toList());
  }
}
