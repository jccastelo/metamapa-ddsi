package ar.edu.utn.frba.dds.vistas.controllers;

import ar.edu.utn.frba.dds.vistas.services.EstadisticaService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EstadisticasController {
  @Autowired
  private EstadisticaService estadisticaService;


  @GetMapping("/estadisticas/criterioCategoria")
  public ResponseEntity<byte[]> importarEstadisticasCategoria(@RequestParam LocalDate fechaInicial,
                                                              @RequestParam LocalDate fechaFinal){
    return this.estadisticaService.importarEstadisticasCategoria(fechaInicial.atStartOfDay(), fechaFinal.atStartOfDay());
  }
  @GetMapping("/estadisticas/criterioProvincia")
  public ResponseEntity<byte[]> importarEstadisticasProvincia(@RequestParam LocalDate fechaInicial,
                                                              @RequestParam LocalDate fechaFinal){
    return this.estadisticaService.importarEstadisticasProvincia(fechaInicial.atStartOfDay(), fechaFinal.atStartOfDay());
  }
  @GetMapping("/estadisticas/criterioProvinciaCategoria")
  public ResponseEntity<byte[]> importarEstadisticasProvinciaCategoria(@RequestParam LocalDate fechaInicial,
                                                              @RequestParam LocalDate fechaFinal,
                                                              @RequestParam String categoriaId){
    return this.estadisticaService.importarEstadisticasProvinciaCategoria(fechaInicial.atStartOfDay(), fechaFinal.atStartOfDay(), categoriaId);
  }
  @GetMapping("/estadisticas/criterioSpam")
  public ResponseEntity<byte[]> importarEstadisticasSpam(@RequestParam LocalDate fechaInicial,
                                                         @RequestParam LocalDate fechaFinal){
    return this.estadisticaService.importarEstadisticasSpam(fechaInicial.atStartOfDay(), fechaFinal.atStartOfDay());
  }
  @GetMapping("/estadisticas/criterioHora")
  public ResponseEntity<byte[]> importarEstadisticasHora(@RequestParam LocalDate fechaInicial,
                                                         @RequestParam LocalDate fechaFinal,
                                                         @RequestParam String categoriaId){
    return this.estadisticaService.importarEstadisticasHora(fechaInicial.atStartOfDay(), fechaFinal.atStartOfDay(), categoriaId);
  }
}

