package ar.edu.utn.frba.dds.fuenteproxy.controllers.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.DesastresNaturalesOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Categoria;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.DesastresNaturalesService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/virgoRutaparaElPostman")
public class DesastresNaturalesController {
  private final DesastresNaturalesService desastresNaturalesService;

  public DesastresNaturalesController(DesastresNaturalesService desastresNaturalesService) {
    this.desastresNaturalesService = desastresNaturalesService;
  }
  @GetMapping("/api/desastres")
  public List<DesastresNaturalesOutputDTO> getAllProducts(
      @RequestParam(required = false) Integer page,
      @RequestParam(required = false) Integer per_page)
  {
    if (page != null && per_page != null) {
      return desastresNaturalesService.getHechosWithParams(page, per_page);
    } else {
      return desastresNaturalesService.getAllHechos();
    }
  }
}
