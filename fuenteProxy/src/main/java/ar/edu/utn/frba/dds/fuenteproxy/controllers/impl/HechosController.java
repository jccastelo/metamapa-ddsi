package ar.edu.utn.frba.dds.fuenteproxy.controllers.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.HechoDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.ProxyDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.FuenteProxyOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.services.IHechoService;
import ar.edu.utn.frba.dds.fuenteproxy.services.IFuenteService;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.SeederService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:8085")
@RequestMapping("/fuenteProxy")
public class HechosController {
  private final SeederService seederService;
  @Autowired
  private final IFuenteService fuenteService;
  @Autowired
  private IHechoService hechoService;

  public HechosController(SeederService seederService, IFuenteService fuenteService) {
    this.seederService = seederService;
    //this.seederService.init2();
    this.fuenteService = fuenteService;
  }

  @GetMapping("/hechos")
  //todo agregar request param categoría, fecha_reporte_desde, fecha_reporte_hasta, DIRECCIONDELAFUENTE, TIPOFUENTE, fecha_acontecimiento_desde, fecha_acontecimiento_hasta, ubicacion.
  public List<HechoOutputDTO> obtenerHechos(@RequestParam String direccionDeLaFuente,
                                            @RequestParam String tipoFuente) {

    Fuente fuenteSolicitada = fuenteService.buscarPorDireccion(direccionDeLaFuente);

    return this.fuenteService.importarSinEliminados(((FuenteProxy)fuenteSolicitada).getProxy().getId());

  }

  @GetMapping("/hechos/{idHecho}")
  public HechoOutputDTO hechoParticular(@PathVariable String idHecho) {

    return this.hechoService.obtenerHecho(idHecho);
  }

  @GetMapping("/seederTest")
  public void iniciarSeeder() {
    this.seederService.init2();
  }

  @GetMapping("/{proxyId}/hechos")
  public ResponseEntity<List<HechoOutputDTO>> obtenerHechoPorProxy(@PathVariable String proxyId) {
    List<HechoOutputDTO> hechos = fuenteService.importarSinEliminados(proxyId);
    return ResponseEntity.ok(hechos);
  }

  @GetMapping("/{id}")
  public ResponseEntity<FuenteProxyOutputDTO> obtenerFuentePorId(@PathVariable String id) {
    Fuente fuente = fuenteService.buscarPorId(id);
    return ResponseEntity.ok(new FuenteProxyOutputDTO(((FuenteProxy)fuente)));
  }

  @GetMapping("/proxys")
  public List<ProxyDto> obtenerProxies() {
    return this.fuenteService.obtenerTodosLosProxies();
  }

  @PostMapping("/hechosEliminados")
  public HechoDto eliminarHecho(@RequestBody HechoDto hechoDto) {
    return this.hechoService.eliminarHecho(hechoDto);
  }
}
