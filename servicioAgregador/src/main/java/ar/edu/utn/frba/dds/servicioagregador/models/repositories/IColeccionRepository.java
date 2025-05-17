package ar.edu.utn.frba.dds.servicioagregador.models.repositories;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;

import java.util.List;
import java.util.Optional;

public interface IColeccionRepository {
  Coleccion save(Coleccion coleccion);
  List<Coleccion> findAll();
  Optional<Coleccion> findById(Long id);
  void delete(Coleccion coleccion);
}
