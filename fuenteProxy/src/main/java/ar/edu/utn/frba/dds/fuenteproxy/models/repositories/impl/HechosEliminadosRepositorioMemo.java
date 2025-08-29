package ar.edu.utn.frba.dds.fuenteproxy.models.repositories.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechosRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Repository;

@Repository
public class HechosEliminadosRepositorioMemo implements IHechosRepository {
  private List<Hecho> listaDeHechos;
  public HechosEliminadosRepositorioMemo(){
    this.listaDeHechos = new ArrayList<>();
  }
  @Override
  public Hecho findById(Long id) {
    return listaDeHechos.stream()
        .filter(h -> h.getId().equals(id))
        .findFirst()
        .orElse(null);
  }
@Override
  public List<Hecho> findAllByTitulo(String titulo) {
    return listaDeHechos.stream()
        .filter(h -> h.getTitulo().equalsIgnoreCase(titulo))
        .collect(Collectors.toList());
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
