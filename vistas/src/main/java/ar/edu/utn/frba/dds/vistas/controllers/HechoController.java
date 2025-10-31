package ar.edu.utn.frba.dds.vistas.controllers;

import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import ar.edu.utn.frba.dds.vistas.services.HechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HechoController {

  @Autowired
  private HechoService hechoService;

  @GetMapping("/hechos/subir")
  public String subirHecho() {
    return "altaDeHechos";
  }

  @GetMapping("/hechos/{id}/editar")
  public String editarHecho(@PathVariable("id") String id, Model model) {
    model.addAttribute("hechoId", id);
    return "editorHechos";
  }

  @GetMapping("/hechos/{id}")
  public String verHecho(@PathVariable("id") String id, Model model) {

    HechoDto hecho = this.hechoService.obtenerHecho(id);

    model.addAttribute("hecho", hecho);

    return "verHechos";
  }

  @GetMapping("/hechos/{id}/eliminar")
  public String eliminarHecho(@PathVariable("id") String id, Model model) {

    HechoDto hecho = this.hechoService.obtenerHecho(id);

    model.addAttribute("hechoId", id);
    model.addAttribute("hecho", hecho);

    return "SolicitudDeEliminacion";
  }

  @PreAuthorize("hasAnyRole('CONTRIBUYENTE', 'ADMINISTRADOR')")
  @PostMapping("/hechos/{id}/eliminar")
  public String eliminarHecho(@PathVariable("id") String id,
                              @RequestParam String motivo,
                              Authentication authentication) {

    String username = authentication.getName();

    this.hechoService.enviarSolicitudEliminacion(id, username, motivo);

    return "redirect:/hechos/" + id;

  }

}
