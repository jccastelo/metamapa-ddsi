package ar.edu.utn.frba.dds.fuenteproxy.models.repositories.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechoRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.stereotype.Repository;

@Repository
public class HechoRepository /*implements IHechoRepository */{
  private List<Hecho> hechosEliminados = new ArrayList<>();

  private String obtenerProximaId() {
    return UUID.randomUUID().toString().replace("-", "");
  }

  //@Override
  public Hecho findById(String id) {
    return this.hechosEliminados.stream().filter(unaHecho -> unaHecho.getId().equals(id)).findFirst().orElse(null);
  }
  //@Override
  public List<Hecho> findByProxy(Proxy proxy) {
    return this.hechosEliminados.stream().filter(hecho -> hecho.getProxy().getNombre().equals(proxy.getNombre())).collect(Collectors.toList());
  }

  //@Override
  public Hecho save(Hecho hecho) {
    if (hecho.getId() == null) {
      hecho.setId(this.obtenerProximaId());
      this.hechosEliminados.add(hecho);
    } else {
      this.hechosEliminados.remove(this.findById(hecho.getId()));
      this.hechosEliminados.add(hecho);
    }
    return hecho;
  }

//@Override
  public List<Hecho> findAllByTitulo(String titulo) {
    return this.hechosEliminados.stream()
        .filter(h -> h.getTitulo().equalsIgnoreCase(titulo))
        .collect(Collectors.toList());
  }

  //@Override
  public void delete(Hecho unHecho) {
    this.hechosEliminados.remove(unHecho);
  }

  //@Override
  public List<Hecho> findAll() {
    return this.hechosEliminados;
  }
}
