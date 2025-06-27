package ar.edu.utn.frba.dds.fuenteproxy.models.repositories.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuentesRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class FuentesRepositoryMemo implements IFuentesRepository {
  private List<Fuente> listaDeFuentes;
  public FuentesRepositoryMemo(){
    this.listaDeFuentes = new ArrayList<>();
  }

  @Override
  public Fuente findById(Long id) {
    return this.listaDeFuentes.stream().filter(unaFuente -> unaFuente.getId() == id).findFirst().orElse(null);
  }

  @Override
  public Fuente findByDireccion(String url) {
    return this.listaDeFuentes.stream().filter(unaFuente -> unaFuente.getDireccionDeLaFuente() == url).findFirst().orElse(null);
  }

  @Override
  public void save(Fuente unaFuente) {
    unaFuente.setID((long) listaDeFuentes.size());
    listaDeFuentes.add(unaFuente);
  }

  @Override
  public void delete(Fuente unaFuente) {
    listaDeFuentes.remove(unaFuente);
  }

  @Override
  public List<Fuente> findAll() {
    return listaDeFuentes;
  }
}
