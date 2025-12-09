package ar.edu.utn.frba.dds.fuenteestatica.controllers;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteestatica.services.SeederService;
import ar.edu.utn.frba.dds.fuenteestatica.services.impl.FuenteEstaticaService;
import ar.edu.utn.frba.dds.fuenteestatica.services.impl.HechoService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.FiltroDto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fuenteEstatica")
@CrossOrigin(origins = "http://localhost:8080")
public class HechosController {
  @Autowired
  private FuenteEstaticaService fuenteService;
  @Autowired
  private HechoService hechoService;
  @Autowired
  private SeederService seederService;

  @GetMapping("/seederTest")
  public void seederTest() {
    System.out.println("Cargando archivos...");
    this.seederService.init();
    this.seederService.init2();
    System.out.println("Carga de archivos finalizada.");
  }

  @GetMapping("/hechos")
  public List<HechoOutputDTO> conseguirTodosLosHechosDeFuente(@RequestParam(required = false) LocalDateTime fechaAlta) {
    List<HechoOutputDTO> hechos;
    if (fechaAlta == null) {
      hechos = this.hechoService.obtenerTodosLosHechos();
    } else {
      hechos = this.hechoService.obtenerLosHechosDesde(fechaAlta);
    }
    return hechos;
  }

  @GetMapping("/{idArchivo}/hechos")
  public List<HechoOutputDTO> conseguirHechosDeArchivo(@PathVariable String idArchivo,
                                                       @ModelAttribute FiltroDto filtroDto) {
    //return this.hechoService.obtenerHechosAPartirDeArchivo(idArchivo)
    return this.hechoService.buscarHechosPorArchivoYFiltros(
        idArchivo,
        filtroDto.getCategoria(),
        filtroDto.getFechaDesde(),
        filtroDto.getFechaHasta(),
        filtroDto.getProvincia(),
        filtroDto.getLocalidad()
    );
  }

  @PatchMapping("/hechos/{hechoId}")
  public HechoOutputDTO eliminarHecho(@PathVariable String hechoId, @RequestBody Map<String, Object> body) {
    Boolean estaEliminado = (Boolean) body.get("estaEliminado");
    return this.hechoService.eliminarHecho(hechoId, estaEliminado);
  }

  @PostMapping("/archivo")
  public ResponseEntity guardarArchivo(@RequestBody ArchivoDto archivoDto) {
    try {
      ArchivoDto archivoGuardado = this.fuenteService.guardarArchivo(archivoDto);
      return ResponseEntity.ok(archivoGuardado);
    } catch (RuntimeException e) {
      return ResponseEntity
          .badRequest()
          .body(Map.of("error",e.getMessage()));
    }
  }

//  @GetMapping("/{idFuente}/hechos")
//  public List<Hecho> getAllHechos(
//      @PathVariable String nombreArchivo,
//      @RequestParam(required = false) Integer page,
//      @RequestParam(required = false) Integer per_page){
//
//      return hechoService.obtenerHechosAPartirDeArchivo(nombreArchivo);
//  }
}
