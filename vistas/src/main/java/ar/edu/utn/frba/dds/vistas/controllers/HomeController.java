package ar.edu.utn.frba.dds.vistas.controllers;

import ar.edu.utn.frba.dds.vistas.services.ColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

  private ColeccionService coleccionService;

  public HomeController(ColeccionService coleccionService) {
    this.coleccionService = coleccionService;
  }

  @GetMapping("/home")
  public String home() {
    return "landing page";
  }

  @GetMapping("/")
  public String landingPage() {
    return "landing page";
  }

  //@PreAuthorize("hasAnyRole('ADMINISTRADOR', 'CONTRIBUYENTE') and hasAnyAuthority('CREAR_COLECCION')")
  @GetMapping("/hechos")
  public String visualizarhechos(Model model) {
    model.addAttribute("colecciones", this.coleccionService.obtenerColecciones());
    return "visualizarHechos";
  }
}
