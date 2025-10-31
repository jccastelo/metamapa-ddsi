package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.dtos.AdministradorDto;
import ar.edu.utn.frba.dds.vistas.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.vistas.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.vistas.dtos.ColeccionDto;
import ar.edu.utn.frba.dds.vistas.dtos.EstadoRevisionDto;
import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import ar.edu.utn.frba.dds.vistas.dtos.ProxyDto;
import ar.edu.utn.frba.dds.vistas.dtos.SolicitudModificacionDto;
import ar.edu.utn.frba.dds.vistas.dtos.auth.RegisterRequest;
import ar.edu.utn.frba.dds.vistas.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.vistas.dtos.input.SolicitudEliminacionInputDto;
import ar.edu.utn.frba.dds.vistas.dtos.output.ColeccionOutputDTO;
import ar.edu.utn.frba.dds.vistas.dtos.output.EstadoSolicitudOutputDto;
import ar.edu.utn.frba.dds.vistas.services.apiServices.AgregadorApiService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.AuthApiService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.DinamicaApiService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.EstaticaApiService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.ProxyApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.scheduling.annotation.Async;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class AdminService {

  private static final Logger logger = LoggerFactory.getLogger(AdminService.class);

  @Autowired
  private EstaticaApiService estaticaApiService;

  @Autowired
  private DinamicaApiService dinamicaApiService;

  @Autowired
  private ProxyApiService proxyApiService;

  @Autowired
  private AgregadorApiService agregadorApiService;

  @Autowired
  private AuthApiService  authApiService;

  public ArchivoDto subirArchivo(MultipartFile file) {
    return this.estaticaApiService.postArchivo(file);
  }

  @Async
  public void subirArchivoAsync(MultipartFile file) {
    try {
      logger.info("Iniciando subida asíncrona de archivo: {}", file.getOriginalFilename());
      this.subirArchivo(file);
      logger.info("Subida asíncrona finalizada: {}", file.getOriginalFilename());
    } catch (Exception e) {
      // Log the exception so it can be reviewed later. We don't rethrow because this is async.
      logger.error("Error durante la subida asíncrona del archivo {}: {}", file.getOriginalFilename(), e.getMessage(), e);
    }
  }

  @Async
  public void subirArchivoAsyncFromBytes(byte[] bytes, String filename) {
    try {
      logger.info("Iniciando subida asíncrona (bytes) de archivo: {}", filename);
      this.estaticaApiService.postArchivoFromBytes(bytes, filename);
      logger.info("Subida asíncrona (bytes) finalizada: {}", filename);
    } catch (Exception e) {
      logger.error("Error durante la subida asíncrona (bytes) del archivo {}: {}", filename, e.getMessage(), e);
    }
  }

  public List<ArchivoDto> obtenerArchivos() {
    return this.estaticaApiService.obtenerArchivos();
  }

  public List<ProxyDto> obtenerProxies() {
    return this.proxyApiService.obtenerProxies();
  }

  public List<CategoriaDto> obtenerCategorias() {
    return this.agregadorApiService.obtenerCategorias();
  }

  public List<ColeccionDto>  obtenerColecciones() {
    return this.agregadorApiService.obtenerColecciones();
  }

  public ColeccionDto obtenerColeccionById(String id) {
    return this.agregadorApiService.getColeccionById(id);
  }

  public void eliminarColeccion(String id) {
    this.agregadorApiService.eliminarColeccion(id);
  }

  public ColeccionDto crearColeccion(ColeccionDto coleccion) {
    return this.agregadorApiService.crearColeccion(coleccion);
  }

  public ColeccionDto editarColeccion(ColeccionDto coleccion) {
    return this.agregadorApiService.editarColeccion(coleccion);
  }

  public List<SolicitudModificacionDto> obtenerSolicitudesModificacionPendientes() {
    return this.dinamicaApiService.obtenerSolicitudesModificacionPendientes();
  }

  public List<HechoDto> obtenerHechosSolicitudes() {
    return this.dinamicaApiService.obtenerHechosEnRevision();
  }

  public void aceptarModificacion(String solicitudId, String adminUser) {
    EstadoRevisionDto estado = new EstadoRevisionDto();

    RegisterRequest info = this.authApiService.conseguirNombreApellido(adminUser);

    AdministradorDto administrador = new AdministradorDto();
    administrador.setNombre(info.getNombre());
    administrador.setApellido(info.getApellido());

    estado.setEstadoRevision("CONFIRMADA");
    estado.setQuienReviso(administrador);

    this.dinamicaApiService.enviarEstadoSolicitud(solicitudId, estado);
  }

  public void rechazarModificacion(String solicitudId, String adminUser) {
    EstadoRevisionDto estado = new EstadoRevisionDto();

    RegisterRequest info = this.authApiService.conseguirNombreApellido(adminUser);

    AdministradorDto administrador = new AdministradorDto();
    administrador.setNombre(info.getNombre());
    administrador.setApellido(info.getApellido());

    estado.setEstadoRevision("RECHAZADA");
    estado.setQuienReviso(administrador);

    this.dinamicaApiService.enviarEstadoSolicitud(solicitudId, estado);
  }

  public void aceptarModificacionConSugerencia(String solicitudId, String adminUser, String sugerencia) {
    EstadoRevisionDto estado = new EstadoRevisionDto();

    RegisterRequest info = this.authApiService.conseguirNombreApellido(adminUser);

    AdministradorDto administrador = new AdministradorDto();
    administrador.setNombre(info.getNombre());
    administrador.setApellido(info.getApellido());

    estado.setEstadoRevision("CONFIRMADA_SUGERENCIA");
    estado.setComentarioSugerencia(sugerencia);
    estado.setQuienReviso(administrador);

    this.dinamicaApiService.enviarEstadoSolicitud(solicitudId, estado);
  }

  public List<SolicitudEliminacionInputDto> obtenerSolicitudesPendientes() {
    return this.agregadorApiService.obtenerSolicitudesEliminacionPendientes();
  }

  public void confirmarSolicitudEliminacion(String solicitudId, String adminUser) {
    EstadoSolicitudOutputDto estado = new EstadoSolicitudOutputDto();

    RegisterRequest info = this.authApiService.conseguirNombreApellido(adminUser);

    AdministradorDto administrador = new AdministradorDto();
    administrador.setNombre(info.getNombre());
    administrador.setApellido(info.getApellido());

    estado.setEstado("CONFIRMADA");
    estado.setAdministrador(administrador);
    this.agregadorApiService.actualizarEstadoSolicitud(solicitudId, estado);
  }

  public void rechazarSolicitudEliminacion(String solicitudId, String adminUser) {
    EstadoSolicitudOutputDto estado = new EstadoSolicitudOutputDto();

    RegisterRequest info = this.authApiService.conseguirNombreApellido(adminUser);

    AdministradorDto administrador = new AdministradorDto();
    administrador.setNombre(info.getNombre());
    administrador.setApellido(info.getApellido());

    estado.setEstado("RECHAZADA");
    estado.setAdministrador(administrador);
    this.agregadorApiService.actualizarEstadoSolicitud(solicitudId, estado);
  }


}
