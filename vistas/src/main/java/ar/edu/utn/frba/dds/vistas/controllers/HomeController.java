package ar.edu.utn.frba.dds.vistas.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
  @GetMapping("/home")
  public String landingPage(){
    return "landing page";
  }

  @GetMapping("/hechos")
  public String visualizarHechos(){
    return "visualizarHechos";
  }
}
