package ar.edu.utn.frba.dds.servicioestadisticas.controllers;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ExportadorDeResultados;
import ar.edu.utn.frba.dds.servicioestadisticas.models.repositories.IResultadoProvinciaRepository;
import ar.edu.utn.frba.dds.servicioestadisticas.services.impl.SeederService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicioEstadisticas")
@CrossOrigin(origins = "http://localhost:8084")
public class EstadisticaController {
  @Autowired
  private SeederService seederService;
  @Autowired
  private IResultadoProvinciaRepository resultadosProvincia;

  @GetMapping("/seederTest")
  public void seederTest() {
    this.seederService.init();
  }

  @GetMapping("/resultadosProvincia")
  public void exportarResultadosProvincia(@RequestParam String ruta){
    ExportadorDeResultados exportador = new ExportadorDeResultados();
    exportador.exportarCSV(ruta, resultadosProvincia.findAll());
  }
}
