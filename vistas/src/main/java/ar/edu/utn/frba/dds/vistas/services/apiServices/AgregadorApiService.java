package ar.edu.utn.frba.dds.vistas.services.apiServices;

import ar.edu.utn.frba.dds.vistas.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.vistas.dtos.ColeccionDto;
import ar.edu.utn.frba.dds.vistas.dtos.input.ColeccionInputDTO;

import java.util.List;

import ar.edu.utn.frba.dds.vistas.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.vistas.dtos.input.SolicitudEliminacionInputDto;
import ar.edu.utn.frba.dds.vistas.dtos.output.ColeccionOutputDTO;
import ar.edu.utn.frba.dds.vistas.dtos.output.EstadoSolicitudOutputDto;
import ar.edu.utn.frba.dds.vistas.services.internal.WebApiCallerService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class AgregadorApiService {
  private final WebClient webClient;
  private String urlAgregador;
  private final WebApiCallerService webApiCallerService;

  public AgregadorApiService(@Value("${url.servicioAgregador}") String urlAgregador,
                             WebApiCallerService webApiCallerService) {
    this.urlAgregador= urlAgregador;
    this.webClient = WebClient.builder().build();
    this.webApiCallerService = webApiCallerService;

  }

  public List<ColeccionDto> obtenerColecciones() {
    return this.webApiCallerService.getListWithoutAuth(urlAgregador + "/colecciones",  ColeccionDto.class);
  }

  public ColeccionDto getColeccionById(String id) {
    return this.webApiCallerService.get(urlAgregador + "/colecciones/" + id, ColeccionDto.class);
  }

  public List<HechoInputDTO> obtenerHechosDeColeccion(String idColeccion) {
    return this.webApiCallerService.getListWithoutAuth(urlAgregador + "/colecciones/" + idColeccion + "/hechos",  HechoInputDTO.class);
  }

  public List<CategoriaDto> obtenerCategorias() {
    return this.webApiCallerService.getList(urlAgregador + "/categorias", CategoriaDto.class);
  }

  public ColeccionDto crearColeccion(ColeccionDto coleccion) {
    return this.webApiCallerService.post(urlAgregador + "/colecciones", coleccion, ColeccionDto.class);
  }

  public ColeccionDto editarColeccion(ColeccionDto coleccion) {
    return this.webApiCallerService.put(urlAgregador + "/colecciones/" + coleccion.getId(), coleccion, ColeccionDto.class);
  }

  public void eliminarColeccion(String idColeccion) {
    this.webApiCallerService.delete(urlAgregador + "/colecciones/" + idColeccion);
  }

  public List<SolicitudEliminacionInputDto> obtenerSolicitudesEliminacionPendientes() {
    return this.webApiCallerService.getList(urlAgregador + "/solicitudes?pendiente=true", SolicitudEliminacionInputDto.class);
  }

  public void actualizarEstadoSolicitud(String solicitudId, EstadoSolicitudOutputDto estado) {
    this.webApiCallerService.post(urlAgregador + "/solicitudes/" + solicitudId + "/estados", estado, EstadoSolicitudOutputDto.class);
  }
}
