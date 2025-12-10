package ar.edu.utn.frba.dds.servicioagregador.services.impl;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Categoria;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.ICategoriaRepository;
import ar.edu.utn.frba.dds.servicioagregador.services.ICategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaService implements ICategoriaService {

  @Autowired
  private ICategoriaRepository categoriaRepository;


  @Override
  public List<CategoriaDto> obtenerCategorias() {
    return this.categoriaRepository.findAll()
        .stream()
        .map(this::categoriaToDto)
        .collect(Collectors.toList());
  }

  private CategoriaDto categoriaToDto(Categoria categoria) {
    CategoriaDto categoriaDto = new CategoriaDto();
    categoriaDto.setId(categoria.getId());
    categoriaDto.setNombre(categoria.getNombre());
    return categoriaDto;
  }
}
