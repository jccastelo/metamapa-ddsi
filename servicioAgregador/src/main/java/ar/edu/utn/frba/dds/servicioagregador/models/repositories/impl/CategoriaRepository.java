package ar.edu.utn.frba.dds.servicioagregador.models.repositories.impl;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Categoria;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.ICategoriaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CategoriaRepository implements ICategoriaRepository {
  private List<Categoria> categorias;

  @Override
  public Categoria findById(Long id) {
    return categorias.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
  }
}
