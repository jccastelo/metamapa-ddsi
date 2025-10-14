package ar.edu.utn.frba.dds.fuentedinamica.controllers;

import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.services.IHechoService;
import ar.edu.utn.frba.dds.fuentedinamica.services.ISolicitudDeModificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/fuenteDinamica")
@CrossOrigin(origins = "http://localhost:8081")
public class HechoController {
  @Autowired
  private IHechoService hechoService;

  @Autowired
  private ISolicitudDeModificacionService solicitudService;

  @GetMapping("/hechos")
  public List<HechoOutputDTO> conseguirTodosLosHechosDeFuente(@RequestParam(required = false) LocalDateTime fechaAlta,
                                                              @RequestParam(required = false) Boolean enRevision) {
    List<HechoOutputDTO> hechos = new ArrayList<>();
    if (fechaAlta == null && enRevision == null) {
      hechos = this.hechoService.obtenerTodosLosHechos();
    } else if (fechaAlta != null) {
      hechos = this.hechoService.obtenerLosHechosDesde(fechaAlta);
    } else if (enRevision != null) {
      hechos = this.solicitudService.obtenerHechos();
    }
    return hechos;
  }

  @PatchMapping("/hechos/{hechoId}")
  public HechoOutputDTO eliminarHecho(@PathVariable String hechoId, @RequestBody Map<String, Object> body) {
    Boolean estaEliminado = (Boolean) body.get("estaEliminado");
    return this.hechoService.eliminarHecho(hechoId, estaEliminado);
  }

  @PostMapping("/hechos")
  public HechoOutputDTO crearHecho(@RequestBody HechoInputDTO hecho) {
    return this.hechoService.crearHecho(hecho);
  }
}
