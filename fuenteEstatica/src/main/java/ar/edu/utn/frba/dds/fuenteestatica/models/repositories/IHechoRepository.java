package ar.edu.utn.frba.dds.fuenteestatica.models.repositories;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;

import java.time.LocalDateTime;
import java.util.List;

public interface IHechoRepository {
  public Hecho save(Hecho unHecho);
  public List<Hecho> findAll();
  public List<Hecho> filtrarPorArchivo(String nombreArchivo);
  public List<Hecho> findDesdeFecha(LocalDateTime fecha);
  public Hecho findById(String id);
}
