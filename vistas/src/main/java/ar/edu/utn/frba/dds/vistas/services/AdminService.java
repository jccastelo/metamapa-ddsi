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

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import ar.edu.utn.frba.dds.vistas.services.internal.WebApiCallerService;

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

  @Autowired
  private WebApiCallerService webApiCallerService;

  public ArchivoDto subirArchivo(MultipartFile file) {
    return this.estaticaApiService.postArchivo(file);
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
    return this.agregadorApiService.obtenerCategoriasSinAut();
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

  @Async
  public void crearColeccionAsync(ColeccionDto coleccion) {
    try {
      logger.info("Iniciando creación asíncrona de colección: {}", coleccion.getNombre());
      // Capturar el access token antes de salir del contexto de request
      ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
      String accessToken = null;
      String refreshToken = null;
      if (attributes != null) {
        HttpServletRequest request = attributes.getRequest();
        Object token = request.getSession().getAttribute("accessToken");
        accessToken = token != null ? token.toString() : null;
        Object rt = request.getSession().getAttribute("refreshToken");
        refreshToken = rt != null ? rt.toString() : null;
      }

      if (accessToken == null) {
        // Si no hay token en sesión, intentamos la vía normal (por si el hilo sigue teniendo contexto)
        this.agregadorApiService.crearColeccion(coleccion);
      } else {
        // Usar un método del ApiService que acepte token explícito para evitar sesión en @Async
        try {
          this.agregadorApiService.crearColeccionConToken(coleccion, accessToken);
        } catch (RuntimeException ex) {
          // Si es 401/403 y tenemos refresh, intentamos una única vez refrescar y reintentar
          if (refreshToken != null && (ex.getMessage().contains("403") || ex.getMessage().contains("401"))) {
            logger.info("Intentando refresh de token en async y reintento de creación de colección");
            var tokens = webApiCallerService.refreshTokensForAsync(refreshToken);
            String newAccess = tokens.getAccessToken();
            this.agregadorApiService.crearColeccionConToken(coleccion, newAccess);
          } else {
            throw ex;
          }
        }
      }
      logger.info("Creación asíncrona de colección finalizada: {}", coleccion.getNombre());
    } catch (Exception e) {
      logger.error("Error durante la creación asíncrona de la colección {}: {}", coleccion.getNombre(), e.getMessage(), e);
    }
  }

  @Async
  public void editarColeccionAsync(ColeccionDto coleccion) {
    try {
      logger.info("Iniciando edición asíncrona de colección: {}", coleccion.getNombre());
      this.agregadorApiService.editarColeccion(coleccion);
      logger.info("Edición asíncrona de colección finalizada: {}", coleccion.getNombre());
    } catch (Exception e) {
      logger.error("Error durante la edición asíncrona de la colección {}: {}", coleccion.getNombre(), e.getMessage(), e);
    }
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

    AdministradorDto administrador = this.armarAdministrador(adminUser);

    estado.setEstadoRevision("CONFIRMADA");
    estado.setQuienReviso(administrador);

    this.dinamicaApiService.enviarEstadoSolicitud(solicitudId, estado);
  }

  public void rechazarModificacion(String solicitudId, String adminUser) {
    EstadoRevisionDto estado = new EstadoRevisionDto();

    AdministradorDto administrador = this.armarAdministrador(adminUser);

    estado.setEstadoRevision("RECHAZADA");
    estado.setQuienReviso(administrador);

    this.dinamicaApiService.enviarEstadoSolicitud(solicitudId, estado);
  }

  public void aceptarModificacionConSugerencia(String solicitudId, String adminUser, String sugerencia) {
    EstadoRevisionDto estado = new EstadoRevisionDto();

    AdministradorDto administrador = this.armarAdministrador(adminUser);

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

    AdministradorDto administrador = this.armarAdministrador(adminUser);

    estado.setEstado("CONFIRMADA");
    estado.setAdministrador(administrador);
    this.agregadorApiService.actualizarEstadoSolicitud(solicitudId, estado);
  }

  public void rechazarSolicitudEliminacion(String solicitudId, String adminUser) {
    EstadoSolicitudOutputDto estado = new EstadoSolicitudOutputDto();

    AdministradorDto administrador = this.armarAdministrador(adminUser);

    estado.setEstado("RECHAZADA");
    estado.setAdministrador(administrador);
    this.agregadorApiService.actualizarEstadoSolicitud(solicitudId, estado);
  }

  private AdministradorDto armarAdministrador(String adminUser) {
    RegisterRequest info = this.authApiService.conseguirNombreApellido(adminUser);

    AdministradorDto administrador = new AdministradorDto();
    administrador.setId(info.getId());
    administrador.setNombre(info.getNombre());
    administrador.setApellido(info.getApellido());

    return administrador;
  }


}
