package ar.edu.utn.frba.dds.servicioagregador.controllers;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.servicioagregador.services.impl.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/servicioAgregacion/categorias")
@CrossOrigin(origins = "http://localhost:8083")
public class CategoriaController {

  @Autowired
  private CategoriaService categoriaService;

  @GetMapping
  public List<CategoriaDto> obtenerCategorias() {
    return categoriaService.obtenerCategorias();
  }

}
