package ar.edu.utn.frba.dds.fuenteproxy.services;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.FiltroDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.ProxyDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import java.util.List;

public interface IFuenteService {

  public Fuente buscarPorId(String id);

  Fuente buscarPorProxy(Proxy proxy);

  List<ProxyDto> obtenerTodosLosProxies();

  List<HechoOutputDTO> importarSinEliminados(String proxyId, FiltroDto filtro);

  public Fuente buscarPorDireccion(String direccion);

}
