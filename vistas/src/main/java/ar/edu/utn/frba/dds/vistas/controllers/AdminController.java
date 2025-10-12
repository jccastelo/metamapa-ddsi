package ar.edu.utn.frba.dds.vistas.controllers;

import ar.edu.utn.frba.dds.vistas.services.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class AdminController {

  @Autowired
  private AdminService adminService;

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

  @GetMapping("/admin/crearColeccion")
  public String crearColeccion() {
    return "";
  }

  @GetMapping("/admin/editarColeccion")
  public String editarColeccion() {
    return "admin/editarColecciones";
  }

  @GetMapping("/admin/gestionEliminacion")
  public String gestionEliminacion() {
    return "admin/eliminacionDeHechos";
  }

}
