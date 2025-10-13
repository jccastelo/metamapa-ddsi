package ar.edu.utn.frba.dds.vistas.controllers;

import ar.edu.utn.frba.dds.vistas.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.vistas.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.vistas.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.vistas.services.ColeccionService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.AgregadorApiService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;


@Controller
public class HomeController {

  private ColeccionService coleccionService;
  @Autowired
  private AgregadorApiService agregadorApiService;

  public HomeController(ColeccionService coleccionService) {
    this.coleccionService = coleccionService;
  }

  @GetMapping("/home")
  public String home() {
    return "landing_page";
  }

  @GetMapping("/")
  public String landingPage() {
    return "landing_page";
  }

  //@PreAuthorize("hasAnyRole('ADMINISTRADOR', 'CONTRIBUYENTE') and hasAnyAuthority('CREAR_COLECCION')")
  @GetMapping("/visualizarHechos")
  public String visualizarhechos(@RequestParam(required = false) String coleccionId, Model model) {

    List<ColeccionInputDTO> colecciones = this.agregadorApiService.obtenerColecciones();
    List<CategoriaDto> categorias = this.agregadorApiService.obtenerCategorias();

    if (!colecciones.isEmpty()) {
      System.out.println("HAY COLECCIONES");
      colecciones.forEach(c -> System.out.println("coleccion: " + c.getClass().getName() + c.getId()));
      //colecciones.forEach(c -> System.out.println("Colección: id=" + c.getId() + ", nombre=" + c.getNombre()));
    } else System.out.println("NO HAY COLECCIONES");


    model.addAttribute("categorias", categorias);
    model.addAttribute("colecciones", colecciones);

    if (coleccionId != null) {
      model.addAttribute("coleccionId", coleccionId);

      List<HechoInputDTO> hechosRed = this.agregadorApiService.obtenerHechosDeColeccion(coleccionId).subList(1,10);
      List<String> etiquetas = this.agregadorApiService.obtenerEtiquetas(coleccionId);

      if (!hechosRed.isEmpty()) {
        System.out.println("HAY HECHOS");
        model.addAttribute("hechos", hechosRed);
      }
      if(!etiquetas.isEmpty()){
        System.out.println("HAY ETIQUETAS");
        model.addAttribute("etiquetas", etiquetas);
      } else System.out.println("NO HAY ETIQUETAS PARA LA COLECCION");
    }
    return "visualizarHechos";
  }
}
