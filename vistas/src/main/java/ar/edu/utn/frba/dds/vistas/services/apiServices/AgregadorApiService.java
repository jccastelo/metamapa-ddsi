package ar.edu.utn.frba.dds.vistas.services.apiServices;

import ar.edu.utn.frba.dds.vistas.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.vistas.dtos.FiltrosDto;
import ar.edu.utn.frba.dds.vistas.dtos.ColeccionDto;
import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import java.util.Arrays;
import java.util.List;
import ar.edu.utn.frba.dds.vistas.dtos.input.SolicitudEliminacionInputDto;
import ar.edu.utn.frba.dds.vistas.dtos.output.EstadoSolicitudOutputDto;
import ar.edu.utn.frba.dds.vistas.dtos.output.SolicitudEliminacionOutputDto;
import ar.edu.utn.frba.dds.vistas.exceptions.NotFoundException;
import ar.edu.utn.frba.dds.vistas.services.internal.WebApiCallerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.util.UriComponentsBuilder;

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

  public List<HechoDto> obtenerHechosDeColeccion(String idColeccion,
                                                 String modoNavegacion,
                                                 FiltrosDto filtros,
                                                 String page,
                                                 String size) {

    UriComponentsBuilder builder = UriComponentsBuilder
        .fromHttpUrl(urlAgregador + "/colecciones/" + idColeccion + "/hechos");

    builder.queryParam("page", page);
    builder.queryParam("size", size);

    if (modoNavegacion != null) {
      builder.queryParam("modoNavegacion", modoNavegacion);
    }

    // Agregamos los filtros solo si no son null
    if (filtros.getFechaAcontecimientoDesde() != null) {
      builder.queryParam("fechaAcontecimientoDesde", filtros.getFechaAcontecimientoDesde());
    }
    if (filtros.getFechaAcontecimientoHasta() != null) {
      builder.queryParam("fechaAcontecimientoHasta", filtros.getFechaAcontecimientoHasta());
    }

    if (filtros.getCategoria() != null && !filtros.getCategoria().isEmpty()) {
      builder.queryParam("categoria", filtros.getCategoria());
    }

    if (filtros.getProvincia() != null && !filtros.getProvincia().isEmpty()) {
      builder.queryParam("provincia", filtros.getProvincia());
    }

    if (filtros.getLocalidad() != null && !filtros.getLocalidad().isEmpty()) {
      builder.queryParam("localidad", filtros.getLocalidad());
    }

    // Hacemos la llamada HTTP usando RestTemplate
    RestTemplate restTemplate = new RestTemplate();
    ResponseEntity<HechoDto[]> response = restTemplate.getForEntity(
        builder.toUriString(), HechoDto[].class
    );
    System.out.println(builder.toUriString());
    return Arrays.asList(response.getBody());
  }

  public List<CategoriaDto> obtenerCategorias() {
    return this.webApiCallerService.getList(urlAgregador + "/categorias", CategoriaDto.class);
  }

  public List<CategoriaDto> obtenerCategoriasSinAut() {
    return this.webApiCallerService.getListWithoutAuth(urlAgregador + "/categorias", CategoriaDto.class);
  }
  
  public List<String> obtenerEtiquetas(String idColeccion){
    return this.webApiCallerService.getListWithoutAuth(urlAgregador + "/colecciones/" + idColeccion + "/etiquetas", String.class);
  }

  public ColeccionDto crearColeccion(ColeccionDto coleccion) {
    return this.webApiCallerService.post(urlAgregador + "/colecciones", coleccion, ColeccionDto.class);
  }

  public ColeccionDto crearColeccionConToken(ColeccionDto coleccion, String accessToken) {
    return this.webApiCallerService.postWithAuth(urlAgregador + "/colecciones", coleccion, accessToken, ColeccionDto.class);
  }

  public ColeccionDto editarColeccion(ColeccionDto coleccion) {
    return this.webApiCallerService.put(urlAgregador + "/colecciones/" + coleccion.getId(), coleccion, ColeccionDto.class);
  }

  public void eliminarColeccion(String idColeccion) {
    this.webApiCallerService.delete(urlAgregador + "/colecciones/" + idColeccion);
  }

  public List<SolicitudEliminacionInputDto> obtenerSolicitudesEliminacionPendientes() {
    return this.webApiCallerService.getListWithoutAuth(urlAgregador + "/solicitudes?pendiente=true", SolicitudEliminacionInputDto.class);
  }

  public void actualizarEstadoSolicitud(String solicitudId, EstadoSolicitudOutputDto estado) {
    this.webApiCallerService.post(urlAgregador + "/solicitudes/" + solicitudId + "/estados", estado, EstadoSolicitudOutputDto.class);
  }

  public HechoDto obtenerHecho(String id) {
    return this.webApiCallerService.getWithoutAuth(urlAgregador + "/hechos/" + id, HechoDto.class);
  }

  public void enviarSolicitudEliminacion(SolicitudEliminacionOutputDto solicitud) {
    this.webApiCallerService.post(urlAgregador + "/solicitudes", solicitud, SolicitudEliminacionInputDto.class);
  }

  public List<ColeccionDto> obtenerColeccionesDestacadas(int cantidad) {
    return this.webApiCallerService.getListWithoutAuth(urlAgregador + "/colecciones?top=" + cantidad, ColeccionDto.class);
  }

  public List<HechoDto> obtenerHechosDestacados(int cantidad, String fechaDe) {
    return this.webApiCallerService.getListWithoutAuth(urlAgregador + "/hechos?top=" + cantidad + "&fechaDe=" + fechaDe, HechoDto.class);
  }
}
