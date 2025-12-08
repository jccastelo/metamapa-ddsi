package ar.edu.utn.frba.dds.servicioagregador.services;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.HechoOutputDTO;

import java.time.LocalDateTime;
import java.util.List;

public interface IHechoService {
  List<HechoOutputDTO> obtenerTodosLosHechos();
  HechoOutputDTO obtenerHechoById(String id);
  List<HechoOutputDTO> obtenerHechosDeFuente(Fuente fuente);
  List<Hecho> obtenerHechosRecientes(Fuente fuente, LocalDateTime fecha);
  HechoOutputDTO editarHecho(String id, HechoInputDTO hechoDto);
  void completarUbicaciones();
  List<HechoOutputDTO> getHechosCargaReciente();
  List<HechoOutputDTO> getHechosAcontecimientoReciente();
}
