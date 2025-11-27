package ar.edu.utn.frba.dds.fuentedinamica.controllers;


import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Administrador;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes.PosibleEstado;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.AdministradorDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.EstadoRevisionDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input.SolicitudDeModificacionInputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.SolicitudDeModificacionOutputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IAdministradorRepository;
import ar.edu.utn.frba.dds.fuentedinamica.services.ISolicitudDeModificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/fuenteDinamica")
@CrossOrigin(origins = "http://localhost:8081")
public class SolicitudController {

  @Autowired
  private ISolicitudDeModificacionService solicitudService;

  @Autowired
  private IAdministradorRepository administradorRepository;

  @PostMapping("/solicitudes")
  public SolicitudDeModificacionOutputDTO crearSolicitud(@RequestBody SolicitudDeModificacionInputDTO solicitudDto) {
    return this.solicitudService.crearSolicitud(solicitudDto);
  }

  @GetMapping("/solicitudes")
  public List<SolicitudDeModificacionOutputDTO> getSolicitudes(@RequestParam(required = false) Boolean pendiente) {
    if (pendiente != null && pendiente) {
      return this.solicitudService.obtenerSolicitudesPendientes();
    }
    return this.solicitudService.obtenerSolicitudes();
  }

  @GetMapping("/solicitudes/{idSolicitud}")
  public SolicitudDeModificacionOutputDTO getSolicitud(@PathVariable String idSolicitud) {
    return this.solicitudService.buscarPorId(idSolicitud);
  }

  @PostMapping("/solicitudes/{idSolicitud}/estados")
  public void crearEstado(@PathVariable String idSolicitud, @RequestBody EstadoRevisionDto estadoDto) {

    Administrador admin = this.mapAdmin(estadoDto.getQuienReviso());

    switch (estadoDto.getEstadoRevision()) {
      case "CONFIRMADA":
        this.solicitudService.aceptarSolicitud(idSolicitud, admin);
        break;
      case "CONFIRMADA_SUGERENCIA":
        this.solicitudService.aceptarConSugerencia(idSolicitud, admin, estadoDto.getComentarioSugerencia());
        break;
      case "RECHAZADA":
        this.solicitudService.rechazarSolicitud(idSolicitud, admin);
        break;
    }
  }

  @GetMapping("/solicitudes/{idSolicitud}/estados")
  public List<EstadoRevisionDto> obtenerEstadosPorIdSolicitud(@PathVariable("idSolicitud") String idSolicitud) {
    return this.solicitudService.obtenerEstadosRevision(idSolicitud);
  }



  private PosibleEstado mapEstadoActual(String estadoActual) {
    return switch (estadoActual) {
      case "PENDIENTE" -> PosibleEstado.PENDIENTE;
      case "CONFIRMADA" -> PosibleEstado.CONFIRMADA;
      case "CONFIRMADA_SUGERENCIA" -> PosibleEstado.CONFIRMADA_SUGERENCIA;
      case "RECHAZADA" -> PosibleEstado.RECHAZADA;
      default -> null;
    };
  }

  private Administrador mapAdmin(AdministradorDto administradorDto) {
    Administrador administrador = this.administradorRepository.findById(administradorDto.getId()).orElse(new Administrador());
    if (administrador.getId() == null) {
      administrador.setId(administradorDto.getId());
      administrador.setNombre(administradorDto.getNombre());
      administrador.setApellido(administradorDto.getApellido());
    }
    return administrador;
  }
}
