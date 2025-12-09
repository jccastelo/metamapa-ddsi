package ar.edu.utn.frba.dds.fuentedinamica.services;

import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.FiltroDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.HechoOutputDTO;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

public interface IHechoService {
  List<HechoOutputDTO> obtenerTodosLosHechos();
  List<HechoOutputDTO> obtenerHechosPorFiltros(FiltroDto filtros);
  HechoOutputDTO obtenerPorId(String id);
  HechoOutputDTO crearHecho(HechoInputDTO hecho);
  HechoOutputDTO eliminarHecho(String id, Boolean estaEliminado);
  List<HechoOutputDTO> obtenerLosHechosDesde(LocalDateTime fecha);
  ContenidoMultimediaDto subirContenidoMultimedia(MultipartFile file);
  HechoOutputDTO obtenerHechoPorId(String id);
}
