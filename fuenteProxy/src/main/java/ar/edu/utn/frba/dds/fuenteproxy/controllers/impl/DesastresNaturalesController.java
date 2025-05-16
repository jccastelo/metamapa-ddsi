package ar.edu.utn.frba.dds.fuenteproxy.controllers.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.DesastresNaturalesOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.DesastresNaturalesService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/virgoRutaparaElPostman?")
public class DesastresNaturalesController {
  private final DesastresNaturalesService desastresNaturalesService;

  public DesastresNaturalesController(DesastresNaturalesService desastresNaturalesService) {
    this.desastresNaturalesService = desastresNaturalesService;
  }
  @GetMapping
  public List<DesastresNaturalesOutputDTO> getAllProducts(
      @RequestParam(required = true) Integer page,
      @RequestParam(required = true) Integer per_page)
  {
    return desastresNaturalesService.getHechosWithParams(page, per_page);
  }
//todo esto deberia devolverme todos los Hechos de la pagina de la url?

}
