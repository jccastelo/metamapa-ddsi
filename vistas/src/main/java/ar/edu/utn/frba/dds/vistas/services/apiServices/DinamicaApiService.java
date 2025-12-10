package ar.edu.utn.frba.dds.vistas.services.apiServices;

import ar.edu.utn.frba.dds.vistas.dtos.EstadoRevisionDto;
import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import ar.edu.utn.frba.dds.vistas.dtos.SolicitudModificacionDto;
import ar.edu.utn.frba.dds.vistas.services.internal.WebApiCallerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class DinamicaApiService {

  private final WebClient webClient;
  private String urlDinamica;
  private final WebApiCallerService webApiCallerService;

  public DinamicaApiService(@Value("${url.fuente.dinamica}") String urlDinamica,
                             WebApiCallerService webApiCallerService) {
    this.urlDinamica = urlDinamica;
    this.webClient = WebClient.builder().build();
    this.webApiCallerService = webApiCallerService;

  }

  public List<SolicitudModificacionDto> obtenerSolicitudesModificacionPendientes() {
    return this.webApiCallerService.getList(urlDinamica + "/solicitudes?pendiente=true", SolicitudModificacionDto.class);
  }

  public List<HechoDto> obtenerHechosEnRevision() {
    return this.webApiCallerService.getList(urlDinamica + "/hechos?enRevision=true", HechoDto.class);
  }

  public void enviarEstadoSolicitud(String solicitudId, EstadoRevisionDto estadoRevisionDto) {
    this.webApiCallerService.post(urlDinamica + "/solicitudes/" + solicitudId + "/estados", estadoRevisionDto, EstadoRevisionDto.class);
  }

  public void subirHecho(HechoDto hechoDto) {
    this.webApiCallerService.post(urlDinamica + "/hechos", hechoDto, HechoDto.class);
  }

  public HechoDto obtenerHecho(String id) {
    return this.webApiCallerService.get(urlDinamica + "/hechos/" + id, HechoDto.class);
  }

  public void enviarSolicitudModificacion(SolicitudModificacionDto solicitudModificacionDto) {
    this.webApiCallerService.post(urlDinamica + "/solicitudes", solicitudModificacionDto, SolicitudModificacionDto.class);
  }

}
