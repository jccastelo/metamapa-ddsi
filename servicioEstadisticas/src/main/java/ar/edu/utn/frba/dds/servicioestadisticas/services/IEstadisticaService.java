package ar.edu.utn.frba.dds.servicioestadisticas.services;

import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.EstadisticaProvinciaDto;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input.ColeccionInputDTO;

import java.time.LocalDateTime;
import java.util.List;

public interface IEstadisticaService {

  public List<EstadisticaProvinciaDto> obtenerEstadisticasProvincias(LocalDateTime fecha); //podemos conseguir a partir de cierto momentom ej ultimas 24 horas

  public void generasEstadisticasProvincia();

}
