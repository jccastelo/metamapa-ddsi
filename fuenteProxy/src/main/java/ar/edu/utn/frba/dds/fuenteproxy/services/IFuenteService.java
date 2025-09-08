package ar.edu.utn.frba.dds.fuenteproxy.services;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import java.util.List;

public interface IFuenteService {

  public Fuente buscarPorId(Long id);
  Fuente buscarPorProxy(Proxy proxy);

  List<HechoOutputDTO> importarSinEliminados(Long proxy);

  public Fuente buscarPorDireccion(String direccion);

}
