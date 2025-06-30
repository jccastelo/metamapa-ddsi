package ar.edu.utn.frba.dds.fuentedinamica.models.repositories;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface IHechoRepository {
  public Hecho findById(String id);
  public Hecho save(Hecho unhecho);
  public void delete(Hecho unHecho);
  public List<Hecho> findAll();
  public List<Hecho> findDesdeFecha(LocalDateTime fecha);
}
