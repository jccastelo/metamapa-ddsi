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
    try {
      HechoDto hecho = this.hechoService.obtenerHechoDinamico(id);
      model.addAttribute("hechoId", id);
      model.addAttribute("hecho", hecho);
      return "editorHechos";
    } catch (Exception e) {
      model.addAttribute("error", "Error al obtener hecho: " + e.getClass().getSimpleName() + " - " + e.getMessage());
      return "editorHechos"; //TODO -> MANEJAR ESTE ERROR DE SOLO DINAMICOS
    }
  }

  @PostMapping("/hechos/{id}/editar")
  public String editarHechoPost(@PathVariable("id") String id,
                                @ModelAttribute("hecho") HechoDto hechoDto,
                                Authentication authentication,
                                Model model) {
    try {
      String username = authentication.getName();
      System.out.println(hechoDto.getFechaDeCarga());
      System.out.println(hechoDto.getContribuyente());
      System.out.println(hechoDto.getEstaEliminado());
      this.hechoService.enviarSolicitudModificacion(id, hechoDto, username);
      return "redirect:/hechos/" + id;
    } catch (Exception e) {
      model.addAttribute("error", "Error al enviar solicitud de modificacion: " + e.getClass().getSimpleName() + " - " + e.getMessage());
      model.addAttribute("hechoId", id);
      model.addAttribute("hecho", hechoDto);
      return "editorHechos";
    }
  }

  @GetMapping("/hechos/{id}")
  public String verHecho(@PathVariable("id") String id, Model model) {

    HechoDto hecho = this.hechoService.obtenerHecho(id);

    System.out.println("HECHO OBTENIDO: " + hecho);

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
