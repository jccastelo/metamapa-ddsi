package ar.edu.utn.frba.dds.fuenteproxy.controllers.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.services.IFuenteService;
import ar.edu.utn.frba.dds.fuenteproxy.services.IapiAConsumirService;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.SeederService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicioFuenteProxy")
public class HechosController {
  private final SeederService seederService;
  private final IFuenteService fuenteService;
  public HechosController(SeederService seederService, IFuenteService fuenteService) {
    this.seederService = seederService;
    this.fuenteService = fuenteService;
  }
  /*@GetMapping("/api/desastres")
  public List<DesastresNaturalesInputDTO> getAllHechos(
      @RequestParam(required = false) Integer page,
      @RequestParam(required = false) Integer per_page)
  {
    if (page != null && per_page != null) {
      return api.getHechosPorPagina(page, per_page);
    } else {
      return api.getAllHechos();
    }
  }
  @GetMapping("/api/Metamapa/{idFuente}")
  public List<DesastresNaturalesInputDTO> getAllHechosMetamapa(
      @RequestParam(required = false) Integer page,
      @RequestParam(required = false) Integer per_page)
  {
      return api.getAllHechos();
  }*/
  @GetMapping("/iniciarRepoFuentes")
  public String iniciarRepoFuentes(){
    seederService.init();
    return "Inicio de repositorio de pruebas exitoso";
  }
  @GetMapping("/{idFuente}")
  public List<HechoOutputDTO> getAllHechosFinal(
      @PathVariable String idFuente,
      @RequestParam(required = false) Integer page,
      @RequestParam(required = false) Integer per_page){
    //todo ver si se puede hacer que el ruteo no sea por id de fuente si no por ip o nombre,
    // algo mas descriptivo, obviamente hay que agregar encontrar por ese campo en el repo y en el service
    return fuenteService.obtenerHechosDeOrigen(page, per_page, Long.valueOf(idFuente));
  }

}
