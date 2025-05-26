package ar.edu.utn.frba.dds.fuentedinamica.models.repositories.impl;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IHechoRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HechoRepository implements IHechoRepository {
  private List<Hecho> hechos;

  public HechoRepository(){
    this.hechos = new ArrayList<>();
  }


  @Override
  public Hecho save(Hecho hecho) {
    hecho.setId((long) this.hechos.size());
    this.hechos.add(hecho);

    return hecho;
  }

  @Override
  public List<Hecho> findAll() {
    return this.hechos;
  }

  @Override
  public Optional<Hecho> findById(Long id) {
    return this.hechos.stream().filter(hecho -> hecho.getId().equals(id)).findFirst();
    //Usamos findFirst porque no tenemos la consistencia de la base de datos. tomamos el primero
  }

  @Override
  public void delete(Hecho hecho) {
    this.hechos.remove(hecho);
  }
}
