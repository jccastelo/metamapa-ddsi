package ar.edu.utn.frba.dds.fuenteestatica.controllers;

import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.fuenteestatica.services.impl.ArchivoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/fuenteEstatica")
@CrossOrigin(origins = "http://localhost:8080")
public class ArchivoController {

  @Autowired
  private ArchivoService archivoService;

  @PostMapping("/archivos")
  public ArchivoDto importarArchivo(@RequestParam("archivo") MultipartFile archivo) {

    return this.archivoService.crearArchivo(archivo);

  }

}
