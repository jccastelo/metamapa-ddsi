package ar.edu.utn.frba.dds.fuenteproxy.models.repositories.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechosRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class HechosRepositorioMemo implements IHechosRepository {
  private List<Hecho> listaDeHechos;
  public HechosRepositorioMemo(){
    this.listaDeHechos= new ArrayList<>();
  }
  @Override
  public Hecho findById(Long id) {
    return null;
  }

  @Override
  public void save(Hecho unhecho) {
    unhecho.setId((long) listaDeHechos.size());
    listaDeHechos.add(unhecho);
  }

  @Override
  public void delete(Hecho unHecho) {

  }

  @Override
  public List<Hecho> findAll() {
    return listaDeHechos;
  }
}
