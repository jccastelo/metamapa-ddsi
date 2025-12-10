package ar.edu.utn.frba.dds.servicioagregador.controllers;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.servicioagregador.services.IHechoService;
import ar.edu.utn.frba.dds.servicioagregador.services.impl.HechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/servicioAgregacion/hechos")
@CrossOrigin(origins = "http://localhost:8083")
public class HechoController {
  @Autowired
  private IHechoService hechoService;

  @GetMapping
  public List<HechoOutputDTO> getHechos(@RequestParam(required = false) Integer top,
                                        @RequestParam(required = false) String fechaDe) {

    if (top != null && fechaDe != null) {
      return switch (fechaDe) {
        case "CARGA" -> this.hechoService.getHechosCargaReciente();
        case "ACONTECIMIENTO" -> this.hechoService.getHechosAcontecimientoReciente();
        default -> this.hechoService.obtenerTodosLosHechos();
      };
    }

    return this.hechoService.obtenerTodosLosHechos();


  }

  @GetMapping("/{id}")
  public HechoOutputDTO getHecho(@PathVariable String id) {
    return this.hechoService.obtenerHechoById(id);
  }

  @PutMapping("/{id}")
  public HechoOutputDTO editarHecho(@PathVariable String id,
                                    @RequestBody HechoInputDTO hechoDto) {
    return this.hechoService.editarHecho(id, hechoDto);
  }
}
