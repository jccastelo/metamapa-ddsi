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
import org.springframework.security.access.prepost.PreAuthorize;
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

@RestController
@RequestMapping("/servicioAgregacion/colecciones")
@CrossOrigin(origins = "http://localhost:8083")
public class ColeccionController {
  private ColeccionService coleccionService;

  public ColeccionController(ColeccionService coleccionService) {
    this.coleccionService = coleccionService;
  }

  @PostMapping
  @PreAuthorize("hasAnyRole('ADMINISTRADOR') and hasAnyAuthority('CREAR_COLECCION')")
  public ColeccionOutputDTO crearColeccion(@RequestBody ColeccionInputDTO coleccionDTO) {
    return this.coleccionService.crearColeccion(coleccionDTO);
  }

  @GetMapping
  public List<ColeccionOutputDTO> getColecciones(@RequestParam(required = false) Integer top) {
    if (top == null) {
      return this.coleccionService.obtenerTodasLasColecciones();
    } else {
      return this.coleccionService.obtenerTopColecciones(top);
    }
  }

  @GetMapping("/{coleccionId}")
  public ColeccionOutputDTO getColeccion(@PathVariable("coleccionId") String coleccionId) {
    return this.coleccionService.obtenerColeccionPorId(coleccionId);
  }

  @DeleteMapping("/{coleccionId}")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR') and hasAnyAuthority('ELIMINAR_COLECCION')")
  public void borrarColeccion(@PathVariable String coleccionId) {
    this.coleccionService.borrarColeccion(coleccionId);
  }

  @PutMapping("/{coleccionId}")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR') and hasAnyAuthority('EDITAR_COLECCION')")
  public ColeccionOutputDTO editarColeccion(@PathVariable String coleccionId, @RequestBody ColeccionInputDTO coleccionDTO) {
    return this.coleccionService.editarColeccion(coleccionId, coleccionDTO);
  }

  @GetMapping("/{coleccionId}/hechos")
  public List<HechoOutputDTO> getHechos(
      @PathVariable String coleccionId,
      @ModelAttribute FiltrosDto filtrosDto,
      @RequestParam(required = false) String modoNavegacion,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size) {

    List<HechoOutputDTO> hechos;

    boolean tieneFiltros = hayFiltros(filtrosDto);

    System.out.println(">>> FILTROS EN COLECCION CONTROLLER: " + filtrosDto);

    if (modoNavegacion == null) {
      return tieneFiltros
          ? coleccionService.obtenerHechosDeColeccionPorIdFiltrados(coleccionId, filtrosDto, page, size)
          : coleccionService.obtenerHechosDeColeccionPorId(coleccionId, page, size);
    } else {
      return tieneFiltros
          ? coleccionService.obtenerHechosDeColeccionPorIdFiltradosPorModo(coleccionId, filtrosDto, modoNavegacion, page, size)
          : coleccionService.obtenerHechosDeColeccionPorIdPorModo(coleccionId, modoNavegacion, page, size);
    }
  }

  @GetMapping("/testConsenso")
  public void consensuarColecciones() {
    var ayer = LocalDateTime.now().minusDays(1);
    this.coleccionService.consensuarColecciones(ayer);
  }

  private boolean hayFiltros(FiltrosDto filtrosDto) {
    return (filtrosDto.getCategoria() != null)
        || (filtrosDto.getEtiquetasId() != null)
        || filtrosDto.getProvincia() != null
        || filtrosDto.getLocalidad() != null
        || filtrosDto.getFechaDeCargaDesde() != null
        || filtrosDto.getFechaDeCargaHasta() != null
        || filtrosDto.getFechaAcontecimientoDesde() != null
        || filtrosDto.getFechaAcontecimientoHasta() != null;
  }
}