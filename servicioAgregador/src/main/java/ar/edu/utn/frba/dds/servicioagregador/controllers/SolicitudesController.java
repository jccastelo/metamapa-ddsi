package ar.edu.utn.frba.dds.servicioagregador.controllers;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.EstadoSolicitudInputDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.SolicitudEliminacionInputDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.EstadoSolicitudOutputDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.SolicitudEliminacionOutputDto;
import ar.edu.utn.frba.dds.servicioagregador.services.ISolicitudService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicioAgregacion/solicitudes")
@CrossOrigin(origins = "http://localhost:8083")
public class SolicitudesController {
  @Autowired
  private ISolicitudService solicitudService;

  @PostMapping
  public SolicitudEliminacionOutputDto crearSolicitud(@RequestBody SolicitudEliminacionInputDto solicitudEliminacionInputDto) {
    return this.solicitudService.crearSolicitud(solicitudEliminacionInputDto);
  }

  @PostMapping("/{solicitudId}/estados")
  public EstadoSolicitudOutputDto modificarSolicitud(@PathVariable String solicitudId, @RequestBody EstadoSolicitudInputDto  estadoSolicitudInputDto) {
    return this.solicitudService.cambiarEstadoSolicitud(solicitudId, estadoSolicitudInputDto);
  }
}
