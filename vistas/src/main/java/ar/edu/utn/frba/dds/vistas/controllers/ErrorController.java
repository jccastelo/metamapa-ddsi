package ar.edu.utn.frba.dds.vistas.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ErrorController {

  @GetMapping("/error/403")
  public String error403() {
    return "error/403";
  }

  @GetMapping("/error/500")
  public String error500() {
    return "error/500";
  }

}
