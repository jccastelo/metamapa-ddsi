package ar.edu.utn.frba.dds.servicioagregador.controllers;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.FiltrosDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.ColeccionOutputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.servicioagregador.services.impl.ColeccionService;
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

@RestController
@RequestMapping("/servicioAgregacion/colecciones")
@CrossOrigin(origins = "http://localhost:8083")
public class ColeccionController {
  private ColeccionService coleccionService;

  public ColeccionController(ColeccionService coleccionService) {
    this.coleccionService = coleccionService;
  }

  @PostMapping
  public ColeccionOutputDTO crearColeccion(@RequestBody ColeccionInputDTO coleccionDTO) {
    return this.coleccionService.crearColeccion(coleccionDTO);
  }

  @GetMapping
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
  public List<HechoOutputDTO> getHechos(@PathVariable String coleccionId, @ModelAttribute FiltrosDto filtrosDto, @RequestParam String modoNavegacion) {
    List<HechoOutputDTO> hechos;
    if (modoNavegacion == null) {
      if (!hayFiltros(filtrosDto)) {
        hechos = this.coleccionService.obtenerHechosDeColeccionPorId(coleccionId);
      } else {
        hechos = this.coleccionService.obtenerHechosDeColeccionPorIdFiltrados(coleccionId, filtrosDto);
      }
    } else {
      if (!hayFiltros(filtrosDto)) {
        hechos = this.coleccionService.obtenerHechosDeColeccionPorIdPorModo(coleccionId, modoNavegacion);
      } else {
        hechos = this.coleccionService.obtenerHechosDeColeccionPorIdFiltradosPorModo(coleccionId, filtrosDto, modoNavegacion);
      }
    } //todo mejorar esto

    return hechos;
  }

  private boolean hayFiltros(FiltrosDto filtrosDto) {
    return (filtrosDto.getCategoriasId() != null)
        || (filtrosDto.getEtiquetasId() != null)
        || filtrosDto.getLatitud() != 0.0 //TODO usar la clase
        || filtrosDto.getLongitud() != 0.0
        || filtrosDto.getFechaDeCargaDesde() != null
        || filtrosDto.getFechaDeCargaHasta() != null
        || filtrosDto.getFechaAcontecimientoDesde() != null
        || filtrosDto.getFechaAcontecimientoHasta() != null;
  }
}