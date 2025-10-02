package ar.edu.utn.frba.dds.servicioestadisticas.services;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.SolicitudEliminacion;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras.CalculadorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras.CalculadorHoraPorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras.CalculadorProvinciaPorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras.CalculadorSpam;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoHoraPorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvinciaPorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoSpam;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.EstadisticaProvinciaDto;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input.SolicitudEliminacionInputDto;
import org.springframework.core.io.ByteArrayResource;

import java.time.LocalDateTime;
import java.util.List;

public interface IEstadisticaService {

  public List<EstadisticaProvinciaDto> obtenerEstadisticasProvincias(LocalDateTime fecha); //podemos conseguir a partir de cierto momentom ej ultimas 24 horas

  public void generasEstadisticasProvincia();

  public void generarEstadisticasCategoria();

  public void generarEstadisticasProvinciaPorCategoria(String categoria);

  public void generarEstadisticasHoraPorCategoria(String categoria);

  public void generarEstadisticasSpam();

  byte[] crearCsvCategoria(LocalDateTime fechaInicial, LocalDateTime fechaFinal);

  byte[] crearCsvProvincia(LocalDateTime fechaInicial, LocalDateTime fechaFinal);

  byte[] crearCsvSpam(LocalDateTime fechaInicial, LocalDateTime fechaFinal);

  byte[] crearCsvProvinciaPorCategoria(String categoria, LocalDateTime fechaInicial, LocalDateTime fechaFinal);

  byte[] crearCsvHoraPorCategoria(String categoria, LocalDateTime fechaInicial, LocalDateTime fechaFinal);

}
