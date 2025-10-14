package ar.edu.utn.frba.dds.servicioagregador.controllers;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.EtiquetaInputDto;
import ar.edu.utn.frba.dds.servicioagregador.services.impl.EtiquetaService;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicioAgregacion/etiquetas")
@CrossOrigin(origins = "http://localhost:8083")
public class EtiquetaController {
  private EtiquetaService etiquetaService;
  @GetMapping
  public List<EtiquetaInputDto> getEtiquetas(){
    return null;
  }
}
