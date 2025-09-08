package ar.edu.utn.frba.dds.fuenteproxy.controllers.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.HechoDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.FuenteProxyOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaDesastresNaturales;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaMetamapa;
import ar.edu.utn.frba.dds.fuenteproxy.services.IHechoService;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.HechoService;
import ar.edu.utn.frba.dds.fuenteproxy.services.IFuenteService;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.SeederService;
import jakarta.websocket.server.PathParam;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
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

    Fuente fuenteSolicitada = fuenteService.buscarPorDireccion(direccionDeLaFuente);//O por id, elegir bien como me mandan desde agregador

    return fuenteSolicitada.importarHechos();

//  @PostMapping("/hechosEliminados")
//  public void eliminarUnHecho(@RequestParam String titulo,
//                              @RequestParam Long id){
//
//  }
  }

  @GetMapping("/seederTest")
  public void iniciarSeeder() {
    this.seederService.init2();
  }

  @GetMapping("/{proxyId}/hechos")
  public ResponseEntity<List<HechoOutputDTO>> obtenerHechoPorProxy(@PathVariable Long proxyId) {
    List<HechoOutputDTO> hechos = fuenteService.importarSinEliminados(proxyId);
    return ResponseEntity.ok(hechos);
  }

  @GetMapping("/{id}")
  public ResponseEntity<FuenteProxyOutputDTO> obtenerFuentePorId(@PathVariable Long id) {
    Fuente fuente = fuenteService.buscarPorId(id);
    return ResponseEntity.ok(new FuenteProxyOutputDTO(((FuenteProxy)fuente)));
  }

  @PostMapping("/hechosEliminados")
  public HechoDto eliminarHecho(@RequestBody HechoDto hechoDto) {
    return this.hechoService.eliminarHecho(hechoDto);
  }
}
