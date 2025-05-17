package ar.edu.utn.frba.dds.servicioagregador.models.repositories;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Categoria;

import java.util.Optional;

public interface ICategoriaRepository {
  Categoria findById(Long id);
}
