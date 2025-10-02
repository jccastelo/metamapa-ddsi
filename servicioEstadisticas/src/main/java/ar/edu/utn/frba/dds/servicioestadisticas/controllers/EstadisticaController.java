package ar.edu.utn.frba.dds.servicioestadisticas.controllers;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ExportadorDeResultados;
import ar.edu.utn.frba.dds.servicioestadisticas.models.repositories.IResultadoProvinciaRepository;
import ar.edu.utn.frba.dds.servicioestadisticas.services.IEstadisticaService;
import ar.edu.utn.frba.dds.servicioestadisticas.services.impl.SeederService;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/servicioEstadisticas")
@CrossOrigin(origins = "http://localhost:8084")
@Tag(name = "Estadisticas", description = "Endpoint para el servicio de estadísticas.")
public class EstadisticaController {
  @Autowired
  private SeederService seederService;
  @Autowired
  private IResultadoProvinciaRepository resultadosProvincia;

  @Autowired
  private IEstadisticaService estadisticaService;

  @Hidden
  @GetMapping("/seederTest")
  public void seederTest() {
    this.seederService.init();
  }

  @GetMapping("/estadisticasCategoria")
  @Operation(
      summary = "Exporta estadísticas por categoría",
      description = "Genera un archivo CSV con estadísticas de una categoría en el rango de fechas especificado"
  )
  @ApiResponse(
      responseCode = "200",
      description = "Archivo CSV generado",
      content = @Content(
          mediaType = "text/csv",
          schema = @Schema(type = "string", format = "binary")
      )
  )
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
  @Operation(
      summary = "Exporta estadísticas por provincia",
      description = "Genera un archivo CSV con estadísticas de una provincia en el rango de fechas especificado"
  )
  @ApiResponse(
      responseCode = "200",
      description = "Archivo CSV generado",
      content = @Content(
          mediaType = "text/csv",
          schema = @Schema(type = "string", format = "binary")
      )
  )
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
  @Operation(
      summary = "Exporta estadísticas por solicitudes spam",
      description = "Genera un archivo CSV con estadísticas de solicitudes rechazadas por spam en el rango de fechas especificado"
  )
  @ApiResponse(
      responseCode = "200",
      description = "Archivo CSV generado",
      content = @Content(
          mediaType = "text/csv",
          schema = @Schema(type = "string", format = "binary")
      )
  )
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
  @Operation(
      summary = "Exporta estadísticas de provincias por categoría",
      description = "Genera un archivo CSV con estadísticas de una provincia en el rango de fechas y categoría especificada"
  )
  @ApiResponse(
      responseCode = "200",
      description = "Archivo CSV generado",
      content = @Content(
          mediaType = "text/csv",
          schema = @Schema(type = "string", format = "binary")
      )
  )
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
  @Operation(
      summary = "Exporta estadísticas de una hora por categoría",
      description = "Genera un archivo CSV con estadísticas de en qué hora hay más hechos de una cierta categoría espeficiada."
  )
  @ApiResponse(
      responseCode = "200",
      description = "Archivo CSV generado",
      content = @Content(
          mediaType = "text/csv",
          schema = @Schema(type = "string", format = "binary")
      )
  )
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
