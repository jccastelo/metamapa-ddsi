package ar.edu.utn.frba.dds.vistas.controllers;

import ar.edu.utn.frba.dds.vistas.services.ColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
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
  public String landingPage(){
    return "landing page";
  }

  @GetMapping("/hechos")
  public String visualizarhechos(Model model){
    /*List<ColeccionOutputDTO> colecciones = new ArrayList<>();
    ColeccionOutputDTO coleccion_prueba = new ColeccionOutputDTO();
    coleccion_prueba.setNombre("epiquisima");
    ColeccionOutputDTO coleccion_prueba1 = new ColeccionOutputDTO();
    coleccion_prueba1.setNombre("epiquisima1");
    colecciones.add(coleccion_prueba);
    colecciones.add(coleccion_prueba1);
    model.addAttribute("colecciones", colecciones);*/
    model.addAttribute("colecciones", this.coleccionService.obtenerColecciones());
    return "visualizarHechos";
  }
}
