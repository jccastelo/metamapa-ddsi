package ar.edu.utn.frba.dds.fuenteproxy.models.repositories;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import java.util.List;

public interface IFuentesRepository {
  public Fuente findById(Long id);
  public Fuente findByDireccion(String url);
  public void save(Fuente unaFuente);
  public void delete(Fuente unaFuente);
  public List<Fuente> findAll();
}
