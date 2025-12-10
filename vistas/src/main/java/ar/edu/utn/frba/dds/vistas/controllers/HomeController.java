package ar.edu.utn.frba.dds.vistas.controllers;


import ar.edu.utn.frba.dds.vistas.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.vistas.dtos.FiltrosDto;
import ar.edu.utn.frba.dds.vistas.dtos.ColeccionDto;
import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import ar.edu.utn.frba.dds.vistas.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.vistas.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.vistas.services.ColeccionService;
import ar.edu.utn.frba.dds.vistas.services.HechoService;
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

  @Autowired
  private ColeccionService coleccionService;

  @Autowired
  private HechoService hechoService;

  @Autowired
  private AgregadorApiService agregadorApiService;

  @GetMapping({"/home", "/"})
  public String home(Model model) {

    var cantidad = 3;

    List<ColeccionDto> coleccionesDestacadas = this.coleccionService.obtenerColeccionesDestacadas(cantidad);
    List<HechoDto> hechosRecientesCarga = this.hechoService.obtenerHechosRecientesPorCarga(cantidad);
    List<HechoDto> hechosRecientesAcontecimiento = this.hechoService.obtenerHechosRecientesPorAcontecimiento(cantidad);

    model.addAttribute("coleccionesDestacadas", coleccionesDestacadas);
    model.addAttribute("hechosRecientesCarga", hechosRecientesCarga);
    model.addAttribute("hechosRecientesAcontecimiento", hechosRecientesAcontecimiento);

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
                                 @RequestParam(required = false) String provincia,
                                 @RequestParam(required = false) String localidad,
                                 @RequestParam(defaultValue = "0") String page,
                                 @RequestParam(defaultValue = "10") String size,
                                 Model model) {


    if (Integer.parseInt(page) < 0) {
      page = "0";
    }

    List<CategoriaDto> categorias = this.agregadorApiService.obtenerCategoriasSinAut();

    List<ColeccionDto> colecciones = this.coleccionService.obtenerColecciones();


    model.addAttribute("categorias", categorias);
    model.addAttribute("colecciones", colecciones);

    if (coleccionId != null) model.addAttribute("coleccionId", coleccionId);
    if (modoNavegacion != null) model.addAttribute("modoNavegacion", modoNavegacion);
    if (categoriaId != null) model.addAttribute("categoriaId", categoriaId);
    if (fechaAcontecimientoDesde != null) model.addAttribute("fechaAcontecimientoDesde", fechaAcontecimientoDesde);
    if (fechaAcontecimientoHasta != null) model.addAttribute("fechaAcontecimientoHasta", fechaAcontecimientoHasta);
    if (provincia != null) model.addAttribute("provincia", provincia);
    if (localidad != null) model.addAttribute("localidad", localidad);

    if (coleccionId != null) {

      FiltrosDto filtrosDto = new FiltrosDto();
      filtrosDto.setFechaAcontecimientoDesde(fechaAcontecimientoDesde != null ? fechaAcontecimientoDesde.atTime(0,0) : null);
      filtrosDto.setFechaAcontecimientoHasta(fechaAcontecimientoHasta != null ? fechaAcontecimientoHasta.atTime(0,0) : null);
      filtrosDto.setCategoria(categoriaId);
      filtrosDto.setProvincia(provincia);
      filtrosDto.setLocalidad(localidad);

      System.out.println(filtrosDto);

      int paginaActual = Integer.parseInt(page);
      int sizeParsed = Integer.parseInt(size);

      // Obtener la colección para saber el tamaño
      ColeccionDto coleccionDto = colecciones.stream()
          .filter(c -> c.getId().equals(coleccionId))
          .findFirst()
          .orElse(null);

      // Obtener los hechos
      List<HechoDto> hechosRed = this.agregadorApiService.obtenerHechosDeColeccion(
          coleccionId, modoNavegacion, filtrosDto, String.valueOf(paginaActual), size);

      boolean hayFiltros = hayFiltrosActivos(filtrosDto);

      // Si no hay resultados y estamos en una página > 0 con filtros, buscar la última página real
      boolean esUltimaPaginaConFiltros = false;
      if ((hechosRed == null || hechosRed.isEmpty()) && paginaActual > 0 && hayFiltros) {
        // Nos pasamos del límite con filtros, buscar la última página real
        int ultimaPaginaReal = paginaActual - 1;
        while (ultimaPaginaReal >= 0) {
          List<HechoDto> hechosPrueba = this.agregadorApiService.obtenerHechosDeColeccion(
              coleccionId, modoNavegacion, filtrosDto, String.valueOf(ultimaPaginaReal), size);
          if (hechosPrueba != null && !hechosPrueba.isEmpty()) {
            // Encontramos la última página real
            paginaActual = ultimaPaginaReal;
            hechosRed = hechosPrueba;
            esUltimaPaginaConFiltros = true; // Marcar que es la última página
            break;
          }
          ultimaPaginaReal--;
        }
      }

      if (hechosRed != null && !hechosRed.isEmpty()) {
        model.addAttribute("hechos", hechosRed);

        // Calcular páginas
        int paginas;

        if (hayFiltros) {
          // CON FILTROS: No mostrar total, permitir avanzar de 5 en 5
          paginas = paginaActual + 5; // Siempre mostrar +5 páginas como navegables
          model.addAttribute("conFiltros", true); // Flag para el HTML
          model.addAttribute("esUltimaPaginaConFiltros", esUltimaPaginaConFiltros);
        } else {
          // SIN FILTROS: Usar el tamaño de la colección
          if (coleccionDto != null) {
            int tamanioTotal = coleccionDto.getTamanio();
            paginas = (int) Math.ceil((double) tamanioTotal / sizeParsed);

            // Validar que no nos pasemos
            if (paginaActual >= paginas) {
              paginaActual = Math.max(0, paginas - 1);
            }
          } else {
            // Fallback si no encontramos la colección
            paginas = paginaActual + 5;
          }
          model.addAttribute("conFiltros", false);
          model.addAttribute("esUltimaPaginaConFiltros", false);
        }

        model.addAttribute("paginas", paginas);
        model.addAttribute("pagina", paginaActual);
      } else {
        // No hay hechos
        model.addAttribute("paginas", 1);
        model.addAttribute("pagina", 0);
        model.addAttribute("conFiltros", hayFiltros);
        model.addAttribute("esUltimaPaginaConFiltros", false);
      }
    }

    return "visualizarHechos";
  }

  @GetMapping("/estadisticas")
  private String descargarEstadisticas(Model model){
    model.addAttribute("categorias", this.coleccionService.obtenerCategorias());
    return "estadisticas";
  }

  // Método auxiliar para detectar si hay filtros activos
  private boolean hayFiltrosActivos(FiltrosDto filtrosDto) {
    return (filtrosDto.getCategoria() != null && !filtrosDto.getCategoria().isEmpty())
        || (filtrosDto.getProvincia() != null && !filtrosDto.getProvincia().isEmpty())
        || (filtrosDto.getLocalidad() != null && !filtrosDto.getLocalidad().isEmpty())
        || filtrosDto.getFechaAcontecimientoDesde() != null
        || filtrosDto.getFechaAcontecimientoHasta() != null;
  }

}
