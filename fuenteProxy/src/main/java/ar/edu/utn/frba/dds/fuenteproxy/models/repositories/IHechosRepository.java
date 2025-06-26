package ar.edu.utn.frba.dds.fuenteproxy.models.repositories;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import java.util.List;

public interface IHechosRepository {
  public Hecho findById(Long id);
  public List<Hecho> findAllByTitulo(String titulo);
  public void save(Hecho unhecho);
  public void delete(Hecho unHecho);
  public List<Hecho> findAll();
}
