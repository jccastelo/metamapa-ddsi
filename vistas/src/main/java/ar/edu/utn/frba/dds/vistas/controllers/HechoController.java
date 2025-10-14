package ar.edu.utn.frba.dds.vistas.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HechoController {

  @GetMapping("/hechos/subir")
  public String subirHecho() {
    return "altaDeHechos";
  }

  // seria /hechos/{id}/editar
  @GetMapping("/hechos/id/editar")
  public String editarHecho() {
    return "editorHechos";
  }

  // seria /hechos/{id}
  @GetMapping("/hechos/id")
  public String verHecho() {
    return "verHechos";
  }

  // /hechos/{id}/eliminar
  @GetMapping("/hechos/id/eliminar")
  public String eliminarHecho() {
    return "SolicitudDeEliminacion";
  }

}
