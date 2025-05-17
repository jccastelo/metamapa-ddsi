package ar.edu.utn.frba.dds.servicioagregador.services;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.ColeccionOutputDTO;

public interface IColeccionService {
  ColeccionOutputDTO crearColeccion(ColeccionInputDTO coleccionDTO);
}
