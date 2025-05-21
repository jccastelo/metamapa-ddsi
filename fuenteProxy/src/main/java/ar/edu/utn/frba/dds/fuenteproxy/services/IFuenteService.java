package ar.edu.utn.frba.dds.fuenteproxy.services;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import java.util.List;

public interface IFuenteService {
  public Fuente buscarPorID(Long id);
  public List<HechoOutputDTO> obtenerHechosDeOrigen(Integer page, Integer per_page, Long id);
}
