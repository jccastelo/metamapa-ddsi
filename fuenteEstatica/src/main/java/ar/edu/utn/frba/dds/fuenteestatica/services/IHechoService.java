package ar.edu.utn.frba.dds.fuenteestatica.services;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.Fuente;

import java.time.LocalDateTime;
import java.util.List;

public interface IHechoService {
  List<Hecho> obtenerHechosDeFuente(Fuente unaFuente);

  List<HechoOutputDTO> buscarHechosPorArchivoYFiltros(String archivoId,
                                                    String categoriaNombre,
                                                    LocalDateTime fechaDesde,
                                                    LocalDateTime fechaHasta,
                                                    String provincia,
                                                    String localidad);

  List<HechoOutputDTO> obtenerHechosAPartirDeArchivo(String nombrearchivo);

  List<HechoOutputDTO> obtenerTodosLosHechos();

  List<HechoOutputDTO> obtenerLosHechosDesde(LocalDateTime fecha);

  HechoOutputDTO eliminarHecho(String hechoId, Boolean estaEliminado);

  void completarUbicaciones();
}
