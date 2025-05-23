package ar.edu.utn.frba.dds.servicioagregador.services;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.ColeccionOutputDTO;
import reactor.core.publisher.Mono;

public interface IColeccionService {
  ColeccionOutputDTO crearColeccion(ColeccionInputDTO coleccionDTO);
  Mono<Void> refrescarColecciones();
}
