package ar.edu.utn.frba.dds.fuenteproxy.services;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;

import java.util.List;

public interface IHechoService {
  List<Hecho> buscarTodos();
}
