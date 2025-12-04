package ar.edu.utn.frba.dds.servicioestadisticas.services;

import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.EstadisticaProvinciaDto;

import java.time.LocalDateTime;
import java.util.List;

public interface IEstadisticaService {

  public List<EstadisticaProvinciaDto> obtenerEstadisticasProvincias(LocalDateTime fecha); //podemos conseguir a partir de cierto momentom ej ultimas 24 horas

  public void generasEstadisticasProvincia();

  public void generarEstadisticasCategoria();

  public void generarEstadisticasProvinciaPorCategoria(List<CategoriaDto> categoria);

  public void generarEstadisticasProvinciaParaTodasLasCategorias();

  public void generarEstadisticasHoraPorCategoria(List<CategoriaDto> categoria);

  public void generarEstadisticasHoraParaTodasLasCategorias();

  public void generarEstadisticasSpam();

  byte[] crearCsvCategoria(LocalDateTime fechaInicial, LocalDateTime fechaFinal);

  byte[] crearCsvProvincia(LocalDateTime fechaInicial, LocalDateTime fechaFinal);

  byte[] crearCsvSpam(LocalDateTime fechaInicial, LocalDateTime fechaFinal);

  byte[] crearCsvProvinciaPorCategoria(String categoria, LocalDateTime fechaInicial, LocalDateTime fechaFinal);

  byte[] crearCsvHoraPorCategoria(String categoria, LocalDateTime fechaInicial, LocalDateTime fechaFinal);

}
