package ar.edu.utn.frba.dds.vistas.controllers;

import ar.edu.utn.frba.dds.vistas.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.vistas.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.vistas.dtos.ColeccionDto;
import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import ar.edu.utn.frba.dds.vistas.dtos.ProxyDto;
import ar.edu.utn.frba.dds.vistas.dtos.SolicitudModificacionDto;
import ar.edu.utn.frba.dds.vistas.dtos.input.SolicitudEliminacionInputDto;
import ar.edu.utn.frba.dds.vistas.services.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class AdminController {

  @Autowired
  private AdminService adminService;

  @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
  @GetMapping("/admin")
  public String admin() {
    return "admin";
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
  @GetMapping("/admin/archivo")
  public String archivo() {
    return "admin/importarHechos";
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR') and hasAnyAuthority('IMPORTAR_ARCHIVO')")
  @PostMapping("/admin/archivo")
  public String subirArchivo(@RequestParam("file") MultipartFile file, Model model) {
    try {

      this.adminService.subirArchivo(file);

      model.addAttribute("mensaje", "Archivo subido correctamente");
    } catch (Exception e) {
      model.addAttribute("error", "Error al subir archivo: " + e.getMessage());
    }

    return "admin/importarHechos";
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR') and hasAnyAuthority('IMPORTAR_ARCHIVO')")
  @PostMapping(value = "/admin/archivo/async", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  @ResponseBody
  public ResponseEntity<Map<String, String>> subirArchivoAsync(@RequestParam("file") MultipartFile file) {
    try {
      byte[] bytes = file.getBytes();
      String filename = file.getOriginalFilename();

      this.adminService.subirArchivoAsyncFromBytes(bytes, filename);

      Map<String, String> resp = new HashMap<>();
      resp.put("status", "ok");
      resp.put("message", "El archivo fue subido correctamente, en breve aparecerán los hechos");

      return ResponseEntity.ok(resp);
    } catch (Exception e) {
      Map<String, String> resp = new HashMap<>();
      resp.put("status", "error");
      resp.put("message", "Error al procesar la subida: " + e.getMessage());
      return ResponseEntity.status(500).body(resp);
    }
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
  @GetMapping("/admin/crearColeccion")
  public String crearColeccion(Model model) {

    List<ArchivoDto> archivos = this.adminService.obtenerArchivos();
    List<ProxyDto> proxies = this.adminService.obtenerProxies();
    List<CategoriaDto> categorias = this.adminService.obtenerCategorias();

    model.addAttribute("archivos", archivos);
    model.addAttribute("proxies", proxies);
    model.addAttribute("categorias", categorias);

    ColeccionDto coleccion = new ColeccionDto();
    model.addAttribute("coleccion", coleccion);

    return "admin/crearColeccion";
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR') and hasAnyAuthority('CREAR_COLECCION')")
  @PostMapping("admin/crearColeccion")
  public String enviarColeccionCreada(@ModelAttribute ColeccionDto coleccion, Model model) {
    try {
      coleccion.getCriterios().forEach(c -> System.out.println(c.getTipo()));
      this.adminService.crearColeccionAsync(coleccion);
      return "redirect:/admin/crearColeccion";
    } catch (Exception e) {
      model.addAttribute("error", e.getMessage());
      model.addAttribute("coleccion", coleccion);
      return "admin/crearColeccion";
    }
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
  @GetMapping("/admin/editarColeccion")
  public String editarColeccion(Model model) {

    List<ColeccionDto> colecciones = this.adminService.obtenerColecciones();
    List<ArchivoDto> archivos = this.adminService.obtenerArchivos();
    List<ProxyDto> proxies = this.adminService.obtenerProxies();
    List<CategoriaDto> categorias = this.adminService.obtenerCategorias();

    model.addAttribute("colecciones", colecciones);
    model.addAttribute("coleccion", new ColeccionDto());
    model.addAttribute("archivos", archivos);
    model.addAttribute("proxies", proxies);
    model.addAttribute("categorias", categorias);

    return "admin/editarColecciones";
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
  @GetMapping("/admin/editarColeccion/{id}")
  public String editarColeccionPorId(@PathVariable String id, Model model) {

    List<ColeccionDto> colecciones = this.adminService.obtenerColecciones();
    ColeccionDto coleccion = this.adminService.obtenerColeccionById(id);
    List<ArchivoDto> archivos = this.adminService.obtenerArchivos();
    List<ProxyDto> proxies = this.adminService.obtenerProxies();
    List<CategoriaDto> categorias = this.adminService.obtenerCategorias();

    model.addAttribute("colecciones", colecciones);
    model.addAttribute("coleccion", coleccion);
    model.addAttribute("archivos", archivos);
    model.addAttribute("proxies", proxies);
    model.addAttribute("categorias", categorias);

    return "admin/editarColecciones";
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR') and hasAnyAuthority('EDITAR_COLECCION')")
  @PostMapping("/admin/editarColeccion")
  public String actualizarColeccion(@ModelAttribute ColeccionDto coleccion, Model model) {
    try {
      System.out.println(coleccion);
      if (coleccion.getFuentesCambiadas() != null && coleccion.getFuentesCambiadas()) {
        this.adminService.editarColeccionAsync(coleccion);
      } else {
        coleccion.setFuentesCambiadas(false);
        this.adminService.editarColeccion(coleccion);
      }
      return "redirect:/admin/editarColeccion";
    } catch (Exception e) {
      List<ColeccionDto> colecciones = this.adminService.obtenerColecciones();
      List<ArchivoDto> archivos = this.adminService.obtenerArchivos();
      List<ProxyDto> proxies = this.adminService.obtenerProxies();
      List<CategoriaDto> categorias = this.adminService.obtenerCategorias();

      model.addAttribute("error", e.getMessage());
      model.addAttribute("coleccion", coleccion);
      model.addAttribute("colecciones", colecciones);
      model.addAttribute("archivos", archivos);
      model.addAttribute("proxies", proxies);
      model.addAttribute("categorias", categorias);
      return "admin/editarColecciones";
    }
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
  @GetMapping("/admin/eliminarColeccion")
  public String eliminarColeccion(Model model) {

    List<ColeccionDto> colecciones = this.adminService.obtenerColecciones();

    model.addAttribute("colecciones", colecciones);

    return "admin/eliminarColecciones";
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR') and hasAnyAuthority('ELIMINAR_COLECCION')")
  @PostMapping("/admin/eliminarColeccion")
  public String eliminarColeccionPost(@RequestParam String coleccionId) {
    this.adminService.eliminarColeccion(coleccionId);
    return "redirect:/admin/eliminarColeccion?eliminada=true";
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
  @GetMapping("/admin/gestionEdicion")
  public String gestionEdicion(Model model) {

    List<SolicitudModificacionDto> solicitudes = this.adminService.obtenerSolicitudesModificacionPendientes();
    List<HechoDto> hechos = this.adminService.obtenerHechosSolicitudes();

    model.addAttribute("solicitudes", solicitudes);
    model.addAttribute("hechosOriginales", hechos);

    return "admin/edicionDeHechos";
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR') and hasAnyAuthority('GESTIONAR_MODIFICACIONES')")
  @PostMapping("/admin/gestionEdicion")
  public String gestionEdicionPost(@RequestParam String solicitudId,
                                   Authentication authentication,
                                   @RequestParam String accion,
                                   @RequestParam(required = false) String sugerencia) {

    String adminUser = authentication.getName();

    switch (accion) {
      case "confirmar" -> this.adminService.aceptarModificacion(solicitudId, adminUser);
      case "rechazar" -> this.adminService.rechazarModificacion(solicitudId, adminUser);
      case "confirmar-sugerencia" -> this.adminService.aceptarModificacionConSugerencia(solicitudId, adminUser, sugerencia);
    }

    return "redirect:/admin/gestionEdicion";
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
  @GetMapping("/admin/gestionEliminacion")
  public String gestionEliminacion(Model model) {

    List<SolicitudEliminacionInputDto> solicitudes = this.adminService.obtenerSolicitudesPendientes();

    model.addAttribute("solicitudes", solicitudes);

    return "admin/eliminacionDeHechos";
  }

  @PreAuthorize("hasAnyRole('ADMINISTRADOR') and hasAnyAuthority('GESTIONAR_ELIMINACIONES')")
  @PostMapping("/admin/gestionEliminacion")
  public String procesarEliminacion(@ModelAttribute SolicitudEliminacionInputDto solicitud,
                                    Authentication authentication,
                                    @RequestParam String accion) {

    String adminUser = authentication.getName();

    if (accion.equals("confirmar")) {
      this.adminService.confirmarSolicitudEliminacion(solicitud.getId(), adminUser);
    } else if (accion.equals("rechazar")) {
      this.adminService.rechazarSolicitudEliminacion(solicitud.getId(), adminUser);
    }

    return "redirect:/admin/gestionEliminacion";
  }

}
