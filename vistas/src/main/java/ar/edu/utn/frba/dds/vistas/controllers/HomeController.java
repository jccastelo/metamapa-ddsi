package ar.edu.utn.frba.dds.vistas.controllers;


import ar.edu.utn.frba.dds.vistas.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.vistas.dtos.FiltrosDto;
import ar.edu.utn.frba.dds.vistas.dtos.ColeccionDto;
import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import ar.edu.utn.frba.dds.vistas.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.vistas.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.vistas.services.ColeccionService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.AgregadorApiService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

import static java.lang.Math.floor;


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

  @GetMapping("/legales")
  public String legales() {
    return "legal";
  }

  //@PreAuthorize("hasAnyRole('ADMINISTRADOR', 'CONTRIBUYENTE') and hasAnyAuthority('CREAR_COLECCION')")
  @GetMapping("/visualizarHechos")
  public String visualizarhechos(@RequestParam(required = false) String coleccionId,
                                 @RequestParam(required = false) String modoNavegacion,
                                 @RequestParam(required = false) LocalDate fechaAcontecimientoDesde,
                                 @RequestParam(required = false) LocalDate fechaAcontecimientoHasta,
                                 @RequestParam(required = false) String categoriaId,
                                 @RequestParam(defaultValue = "0") String page,
                                 @RequestParam(defaultValue = "10") String size,
                                 Model model) {


    if ( Integer.parseInt(page) < 0) {
      page = "0";
    }

    List<CategoriaDto> categorias = this.agregadorApiService.obtenerCategoriasSinAut();

    List<ColeccionDto> colecciones = this.coleccionService.obtenerColecciones();


    model.addAttribute("categorias", categorias);
    model.addAttribute("colecciones", colecciones);
    // Persist selected filters
    if (coleccionId != null) model.addAttribute("coleccionId", coleccionId);
    if (modoNavegacion != null) model.addAttribute("modoNavegacion", modoNavegacion);
    if (categoriaId != null) model.addAttribute("categoriaId", categoriaId);
    if (fechaAcontecimientoDesde != null) model.addAttribute("fechaAcontecimientoDesde", fechaAcontecimientoDesde);
    if (fechaAcontecimientoHasta != null) model.addAttribute("fechaAcontecimientoHasta", fechaAcontecimientoHasta);

    if (coleccionId != null) {
      List<String> etiquetas = this.agregadorApiService.obtenerEtiquetas(coleccionId);

      FiltrosDto filtrosDto = new FiltrosDto();
      filtrosDto.setFechaAcontecimientoDesde(fechaAcontecimientoDesde != null ? fechaAcontecimientoDesde.atTime(0,0) : null);
      filtrosDto.setFechaAcontecimientoHasta(fechaAcontecimientoHasta != null ? fechaAcontecimientoHasta.atTime(0,0) : null);
      //filtrosDto.setEtiqueta(etiqueta);
      filtrosDto.setCategoria(categoriaId);

      int tamanioC = colecciones.stream().filter(c -> c.getId().equals(coleccionId)).findFirst().map(ColeccionDto::getTamanio).orElse(0);

      int pagina = tamanioC/Integer.parseInt(size);

      if ( Integer.parseInt(page) > pagina) {
        page = String.valueOf(pagina);
      }

      model.addAttribute("paginas", pagina);

      model.addAttribute("pagina", page);

      List<HechoDto> hechosRed = this.agregadorApiService.obtenerHechosDeColeccion(coleccionId, modoNavegacion, filtrosDto, page, size);

      if (hechosRed != null && !hechosRed.isEmpty()) {
        model.addAttribute("hechos", hechosRed);
      }
      if(!etiquetas.isEmpty()){
        model.addAttribute("etiquetas", etiquetas);
      } else System.out.println("NO HAY ETIQUETAS PARA LA COLECCION");
    }


    return "visualizarHechos";
  }

  @GetMapping("/verHecho/{id}")
  public String verHecho(@PathVariable String id,
                         Model model){
    HechoDto hecho = this.agregadorApiService.obtenerHecho(id);
    model.addAttribute("hecho", hecho);
    return "verHechos";
  }

}
