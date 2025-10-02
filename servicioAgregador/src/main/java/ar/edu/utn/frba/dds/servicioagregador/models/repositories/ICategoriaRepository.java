package ar.edu.utn.frba.dds.servicioagregador.models.repositories;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ICategoriaRepository extends JpaRepository<Categoria, String> {
  Categoria findCategoriaByNombre(String nombre);

  Categoria findCategoriaById(String categoriaId);

  Optional<Categoria> findByNombre(String normalizado);
}
