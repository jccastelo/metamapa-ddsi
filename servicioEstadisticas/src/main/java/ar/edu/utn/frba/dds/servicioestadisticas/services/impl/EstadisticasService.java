package ar.edu.utn.frba.dds.servicioestadisticas.services.impl;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.CalculadorProvincia;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.ResultadoProvincia;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.EstadisticaProvinciaDto;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.servicioestadisticas.services.IEstadisticaService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EstadisticasService implements IEstadisticaService {
  @Override
  public List<EstadisticaProvinciaDto> obtenerEstadisticasProvincias(LocalDateTime fecha) {
    return List.of(); //TODO -> CON LA BBD TRAEMOS TODO
  }

  @Override
  public void generasEstadisticasProvincia() {

    //TODO -> TRAER COLECCIONES CON UN GET AL AGREGADOR. QUIZAS ACÁ EL WEBCLIENT?

    CalculadorProvincia calculador = new CalculadorProvincia();

    List<Coleccion> colecciones = coleccionesDto
        .stream()
        .map(c -> this.coleccionFromDto(c))
        .collect(Collectors.toList());

    colecciones.forEach(coleccion -> {
      ResultadoProvincia resultado = calculador.provinciaConMasHechos(coleccion);
      this.resultadoProvinciaRepository.save(resultado); // TODO -> tenemos q hacer esto, con los repos y la estrategia q decidamos
    });
  }



  // DTO CONVERTER / TRANSFORMER

  private Coleccion coleccionFromDto(ColeccionInputDTO coleccionInputDTO) {
    Coleccion coleccion = new Coleccion(coleccionInputDTO.getNombre());
    coleccion.setDescripcion(coleccionInputDTO.getDescripcion());
    coleccion.setId(coleccionInputDTO.getId());
    return coleccion;
  }
}
