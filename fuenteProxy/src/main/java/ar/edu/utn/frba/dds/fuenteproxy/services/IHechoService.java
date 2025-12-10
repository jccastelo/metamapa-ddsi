package ar.edu.utn.frba.dds.fuenteproxy.services;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.FiltroDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.HechoDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;

import java.util.List;

public interface IHechoService {

  List<HechoOutputDTO> obtenerHechos(FuenteProxy fuente, FiltroDto filtro);

  List<Hecho> buscarTodosLosEliminados();

  HechoDto eliminarHecho(HechoDto hechoDto);

  HechoOutputDTO obtenerHecho(String hechoId);

  List<Hecho> buscarPorProxy(Proxy proxy);

  void guardarTodos(List<HechoOutputDTO> hechos, Proxy proxy);

  void completarUbicaciones();
}
