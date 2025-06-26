package ar.edu.utn.frba.dds.fuenteproxy.controllers.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaDesastresNaturales;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaMetamapa;
import ar.edu.utn.frba.dds.fuenteproxy.services.IHechoService;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.HechoService;
import ar.edu.utn.frba.dds.fuenteproxy.services.IFuenteService;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.SeederService;
import jakarta.websocket.server.PathParam;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fuenteproxy")
public class HechosController {
  private final SeederService seederService;
  private final IFuenteService fuenteService;
  private final IHechoService hechoService;

  public HechosController(SeederService seederService, IHechoService hechoService, IFuenteService fuenteService) {
    this.seederService = seederService;
    this.fuenteService = fuenteService;
    this.hechoService = hechoService;
  }
  @GetMapping("/hechos")
  //todo agregar request param categoría, fecha_reporte_desde, fecha_reporte_hasta, DIRECCIONDELAFUENTE, fecha_acontecimiento_desde, fecha_acontecimiento_hasta, ubicacion.

  public List<HechoOutputDTO> obtenerHechos(){
    /*EstrategiaImportacionProxy miEstrategia = new EstrategiaMetamapa("https://1906810b-764c-44e4-a887-b1daa0d7c9db.mock.pstmn.io");

    if(miEstrategia.obtenerHechosDeFuente().isEmpty()){
      System.out.printf("Lista Vacia");
      return null;
    }

    else return miEstrategia.obtenerHechosDeFuente();*/
    return null;
  }
  //@GetMapping("/colecciones")
  //@GetMapping("/colecciones/{identificador}/hechos")
  //@PostMapping("/solicitudes")
  @PostMapping("/hechosEliminados")
  public void eliminarUnHecho(@RequestParam String titulo,
                              @RequestParam Long id){

  }
}
