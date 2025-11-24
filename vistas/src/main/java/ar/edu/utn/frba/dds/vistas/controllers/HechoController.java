package ar.edu.utn.frba.dds.vistas.controllers;

import ar.edu.utn.frba.dds.vistas.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import ar.edu.utn.frba.dds.vistas.dtos.HechoDtoSubir;
import ar.edu.utn.frba.dds.vistas.services.HechoService;
import ar.edu.utn.frba.dds.vistas.services.mapper.HechoDtoSubirMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HechoController {

  @Autowired
  private HechoService hechoService;

  @Autowired
  private HechoDtoSubirMapper hechoDtoSubirMapper;

  @GetMapping("/hechos/subir")
  public String subirHecho(Model model) {
    model.addAttribute("hechoDtoSubir", new HechoDtoSubir());
    return "altaDeHechos";
  }

  @PostMapping("/hechos/subir")
  public String subirHechoPost(@ModelAttribute("hechoDtoSubir") HechoDtoSubir hechoDtoSubir,
                               Model model,
                               Authentication authentication) {
    try {
      String username = authentication.getName();
      hechoDtoSubir.getContenidoMultimedia().forEach(cm -> {
        System.out.println(cm.getTipoContenido());
      });
      this.hechoService.subirHecho(this.hechoDtoSubirMapper.mappearDto(hechoDtoSubir), username);
      return "redirect:/hechos/subir";
    } catch (Exception e) {
      model.addAttribute("error", "Error al subir hecho: " + e.getClass().getSimpleName() + " - " + e.getMessage());
      model.addAttribute("hechoDtoSubir", hechoDtoSubir);
      return "altaDeHechos";
    }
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
