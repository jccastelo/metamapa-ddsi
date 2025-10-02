package ar.edu.utn.frba.dds.servicioagregador.controllers;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso.AlgoAbsoluta;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.CriterioDePertenencia;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.FiltrosDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.ColeccionOutputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.servicioagregador.services.impl.ColeccionService;
import java.time.LocalDateTime;
import java.util.ArrayList;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Controller
@RequestMapping("/servicioAgregacion/colecciones")
@CrossOrigin(origins = "http://localhost:8083")
public class ColeccionController {
  private ColeccionService coleccionService;

  public ColeccionController(ColeccionService coleccionService) {
    this.coleccionService = coleccionService;
  }

  @GetMapping
  public String visualizarhechos(Model model){
    /*List<ColeccionOutputDTO> colecciones = new ArrayList<>();
    ColeccionOutputDTO coleccion_prueba = new ColeccionOutputDTO();
    coleccion_prueba.setNombre("epiquisima");
    ColeccionOutputDTO coleccion_prueba1 = new ColeccionOutputDTO();
    coleccion_prueba1.setNombre("epiquisima1");
    colecciones.add(coleccion_prueba);
    colecciones.add(coleccion_prueba1);
    model.addAttribute("colecciones", colecciones);*/
    model.addAttribute("colecciones", this.getColecciones());
    return "visualizarHechos";
  }
  @PostMapping
  public ColeccionOutputDTO crearColeccion(@RequestBody ColeccionInputDTO coleccionDTO) {
    return this.coleccionService.crearColeccion(coleccionDTO);
  }

  //@GetMapping
  public List<ColeccionOutputDTO> getColecciones() {
    return this.coleccionService.obtenerTodasLasColecciones();
  }

  @DeleteMapping("/{coleccionId}")
  public void borrarColeccion(@PathVariable String coleccionId) {
    this.coleccionService.borrarColeccion(coleccionId);
  }

  @PutMapping("/{coleccionId}")
  public ColeccionOutputDTO editarColeccion(@PathVariable String coleccionId, @RequestBody ColeccionInputDTO coleccionDTO) {
    return this.coleccionService.editarColeccion(coleccionId, coleccionDTO);
  }

  @GetMapping("/{coleccionId}/hechos")
  public List<HechoOutputDTO> getHechos(
      @PathVariable String coleccionId,
      @ModelAttribute FiltrosDto filtrosDto,
      @RequestParam(required = false) String modoNavegacion) {

    List<HechoOutputDTO> hechos;

    boolean tieneFiltros = hayFiltros(filtrosDto);

    if (modoNavegacion == null) {
      return tieneFiltros
          ? coleccionService.obtenerHechosDeColeccionPorIdFiltrados(coleccionId, filtrosDto)
          : coleccionService.obtenerHechosDeColeccionPorId(coleccionId);
    } else {
      return tieneFiltros
          ? coleccionService.obtenerHechosDeColeccionPorIdFiltradosPorModo(coleccionId, filtrosDto, modoNavegacion)
          : coleccionService.obtenerHechosDeColeccionPorIdPorModo(coleccionId, modoNavegacion);
    }
  }

  private boolean hayFiltros(FiltrosDto filtrosDto) {
    return (filtrosDto.getCategoria() != null)
        || (filtrosDto.getEtiquetasId() != null)
        || filtrosDto.getLatitud() != null
        || filtrosDto.getLongitud() != null
        || filtrosDto.getFechaDeCargaDesde() != null
        || filtrosDto.getFechaDeCargaHasta() != null
        || filtrosDto.getFechaAcontecimientoDesde() != null
        || filtrosDto.getFechaAcontecimientoHasta() != null;
  }
}