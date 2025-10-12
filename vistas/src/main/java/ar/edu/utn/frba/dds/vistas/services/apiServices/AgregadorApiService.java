package ar.edu.utn.frba.dds.vistas.services.apiServices;

import ar.edu.utn.frba.dds.vistas.dtos.CategoriaDto;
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

  public List<ColeccionInputDTO> obtenerColecciones() {
    return this.webApiCallerService.getListWithoutAuth(urlAgregador + "/colecciones",  ColeccionInputDTO.class);
  }

  public List<HechoInputDTO> obtenerHechosDeColeccion(String idColeccion) {
    return this.webApiCallerService.getListWithoutAuth(urlAgregador + "/colecciones/" + idColeccion + "/hechos",  HechoInputDTO.class);
  }

  public List<CategoriaDto> obtenerCategorias() {
    return this.webApiCallerService.getList(urlAgregador + "/categorias", CategoriaDto.class);
  }

  public ColeccionOutputDTO crearColeccion(ColeccionOutputDTO coleccion) {
    return this.webApiCallerService.post(urlAgregador + "/colecciones", coleccion, ColeccionOutputDTO.class);
  }

  public List<SolicitudEliminacionInputDto> obtenerSolicitudesEliminacionPendientes() {
    return this.webApiCallerService.getList(urlAgregador + "/solicitudes?pendiente=true", SolicitudEliminacionInputDto.class);
  }

  public void actualizarEstadoSolicitud(String solicitudId, EstadoSolicitudOutputDto estado) {
    this.webApiCallerService.post(urlAgregador + "/solicitudes/" + solicitudId + "/estados", estado, EstadoSolicitudOutputDto.class);
  }
}
