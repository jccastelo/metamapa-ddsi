package ar.edu.utn.frba.dds.servicioagregador.services;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Categoria;

import java.time.LocalDateTime;

public interface INormalizadorService {

  String normalizarCategoria(String nombre);

  String normalizarProvincia(String provincia);

  String normalizarPais(String pais);

  String normalizarLocalidad(String localidad);

}
