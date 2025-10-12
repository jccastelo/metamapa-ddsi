package ar.edu.utn.frba.dds.servicioagregador.services;


import ar.edu.utn.frba.dds.servicioagregador.models.dtos.CategoriaDto;

import java.util.List;

public interface ICategoriaService {

  List<CategoriaDto> obtenerCategorias();

}
