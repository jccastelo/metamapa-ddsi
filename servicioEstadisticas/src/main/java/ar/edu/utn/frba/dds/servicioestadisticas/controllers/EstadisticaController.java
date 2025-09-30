package ar.edu.utn.frba.dds.servicioestadisticas.controllers;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ExportadorDeResultados;
import ar.edu.utn.frba.dds.servicioestadisticas.models.repositories.IResultadoProvinciaRepository;
import ar.edu.utn.frba.dds.servicioestadisticas.services.IEstadisticaService;
import ar.edu.utn.frba.dds.servicioestadisticas.services.impl.SeederService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/servicioEstadisticas")
@CrossOrigin(origins = "http://localhost:8084")
public class EstadisticaController {
  @Autowired
  private SeederService seederService;
  @Autowired
  private IResultadoProvinciaRepository resultadosProvincia;

  @Autowired
  private IEstadisticaService estadisticaService;

  @GetMapping("/seederTest")
  public void seederTest() {
    this.seederService.init();
  }

  @GetMapping("/resultadosProvincia")
  public void exportarResultadosProvincia(@RequestParam String ruta) {
    ExportadorDeResultados exportador = new ExportadorDeResultados();
    exportador.exportarCSV(ruta, resultadosProvincia.findAll());
  }

  @GetMapping("/estadisticasCategoria")
  public ResponseEntity<Resource> exportarEstadisticaCategoria(@RequestParam LocalDateTime fechaInicial,
                                                               @RequestParam LocalDateTime fechaFinal) {

    var bytes = this.estadisticaService.crearCsvCategoria(fechaInicial, fechaFinal);

    ByteArrayResource resource = new ByteArrayResource(bytes);

    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=estadisticasCategoria.csv")
        .contentType(MediaType.parseMediaType("text/csv"))
        .contentLength(bytes.length)
        .body(resource);
  }

  @GetMapping("/estadisticasProvincia")
  public ResponseEntity<Resource> exportarEstadisticaProvincia(@RequestParam LocalDateTime fechaInicial,
                                                               @RequestParam LocalDateTime fechaFinal) {

    var bytes = this.estadisticaService.crearCsvProvincia(fechaInicial, fechaFinal);

    ByteArrayResource resource = new ByteArrayResource(bytes);

    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=estadisticasProvincia.csv")
        .contentType(MediaType.parseMediaType("text/csv"))
        .contentLength(bytes.length)
        .body(resource);

  }

  @GetMapping("/estadisticasSpam")
  public ResponseEntity<Resource> exportarEstadisticaSpam(@RequestParam LocalDateTime fechaInicial,
                                                          @RequestParam LocalDateTime fechaFinal) {

    var bytes = this.estadisticaService.crearCsvSpam(fechaInicial, fechaFinal);

    ByteArrayResource resource = new ByteArrayResource(bytes);

    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=estadisticasSpam.csv")
        .contentType(MediaType.parseMediaType("text/csv"))
        .contentLength(bytes.length)
        .body(resource);

  }

  @GetMapping("/estadisticasProvinciaCategoria")
  public ResponseEntity<Resource> exportarEstadisticaProvinciaPorCategoria(@RequestParam String categoria,
                                                                          @RequestParam LocalDateTime fechaInicial,
                                                                          @RequestParam LocalDateTime fechaFinal) {

    var bytes = this.estadisticaService.crearCsvProvinciaPorCategoria(categoria, fechaInicial, fechaFinal);

    ByteArrayResource resource = new ByteArrayResource(bytes);

    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=estadisticasProvincia" + categoria + ".csv")
        .contentType(MediaType.parseMediaType("text/csv"))
        .contentLength(bytes.length)
        .body(resource);

  }

  @GetMapping("/estadisticasHora")
  public ResponseEntity<Resource> exportarEstadisticaHoraPorCategoria(@RequestParam String categoria,
                                                                     @RequestParam LocalDateTime fechaInicial,
                                                                     @RequestParam LocalDateTime fechaFinal) {

    var bytes = this.estadisticaService.crearCsvHoraPorCategoria(categoria, fechaInicial, fechaFinal);

    ByteArrayResource resource = new ByteArrayResource(bytes);

    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=estadisticasHora" + categoria + ".csv")
        .contentType(MediaType.parseMediaType("text/csv"))
        .contentLength(bytes.length)
        .body(resource);

  }

}
