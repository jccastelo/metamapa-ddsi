/* package ar.edu.utn.frba.dds.fuentedinamica.models.repositories.impl;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IHechoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class HechoRepository implements IHechoRepository {
  private List<Hecho> hechos;

  public HechoRepository(){
    this.hechos = new ArrayList<>();
  }


  private String obtenerProximaId() {
    return UUID.randomUUID().toString().replace("-", "");
  }

  @Override
  public Hecho save(Hecho hecho) {
    if (hecho.getId() == null) {
      hecho.setId(this.obtenerProximaId());
      this.hechos.add(hecho);
    } else {
      this.hechos.remove(this.findById(hecho.getId()));
      this.hechos.add(hecho);
    }
    return hecho;
  }

  @Override
  public List<Hecho> findAll() {
    return this.hechos;
  }

  @Override
  public Hecho findById(String id) {
    return this.hechos.stream().filter(hecho -> hecho.getId().equals(id)).findFirst().orElse(null);
  }

  @Override
  public List<Hecho> findDesdeFecha(LocalDateTime fecha) {
    return this.hechos.stream().filter(hecho -> hecho.getFechaDeCarga().isAfter(fecha)).collect(Collectors.toList());
  }

  @Override
  public void delete(Hecho hecho) {
    this.hechos.remove(hecho);
  }
}

 */
