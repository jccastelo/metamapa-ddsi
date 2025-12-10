package ar.edu.utn.frba.dds.servicioestadisticas.services.impl;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.SolicitudEliminacion;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras.CalculadorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras.CalculadorHoraPorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras.CalculadorProvincia;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.Categoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras.CalculadorProvinciaPorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.calculadoras.CalculadorSpam;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.exportadores.ExportadorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.exportadores.ExportadorHoraPorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.exportadores.ExportadorProvincia;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.exportadores.ExportadorProvinciaPorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.exportadores.ExportadorSpam;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ExportadorDeResultados;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoHoraPorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvincia;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvinciaPorCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoSpam;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.ubicacion.Ubicacion;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.EstadisticaProvinciaDto;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioestadisticas.models.dtos.input.SolicitudEliminacionInputDto;
import ar.edu.utn.frba.dds.servicioestadisticas.models.repositories.IResultadoCategoriaRepository;
import ar.edu.utn.frba.dds.servicioestadisticas.models.repositories.IResultadoHoraPorCategoriaRepository;
import ar.edu.utn.frba.dds.servicioestadisticas.models.repositories.IResultadoProvinciaPorCategoriaRepository;
import ar.edu.utn.frba.dds.servicioestadisticas.models.repositories.IResultadoProvinciaRepository;
import ar.edu.utn.frba.dds.servicioestadisticas.models.repositories.IResultadoSpamRepository;
import ar.edu.utn.frba.dds.servicioestadisticas.services.IEstadisticaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class EstadisticasService implements IEstadisticaService {

  @Autowired
  private IResultadoProvinciaRepository repoProvincia;

  @Autowired
  private IResultadoCategoriaRepository repoCategoria;

  @Autowired
  private IResultadoHoraPorCategoriaRepository repoHoraPorCategoria;

  @Autowired
  private IResultadoProvinciaPorCategoriaRepository  repoProvinciaPorCategoria;

  @Autowired
  private IResultadoSpamRepository  repoSpam;

  private WebClient webClient;

  public EstadisticasService(@Value("${url.servicioAgregador}") String servicioAgregadorUrl) {
    this.webClient = WebClient.builder().baseUrl(servicioAgregadorUrl).build();
  }

  @Override
  public List<EstadisticaProvinciaDto> obtenerEstadisticasProvincias(LocalDateTime fecha) {
    return List.of(); //TODO -> CON LA BBD TRAEMOS TODO
  }

  @Override
  public void generasEstadisticasProvincia() {

    List<Coleccion> colecciones = this.webClient
        .get()
        .uri("/colecciones")
        .retrieve()
        .bodyToFlux(ColeccionInputDTO.class)
        .map(this::coleccionFromDto)
        .collectList()
        .block();

    CalculadorProvincia calculador = new CalculadorProvincia();

    colecciones.forEach(coleccion -> {

      List<Hecho> hechos = this.webClient
          .get()
          .uri("/colecciones/{coleccionId}/hechos", coleccion.getId())
          .retrieve()
          .bodyToFlux(HechoInputDTO.class)
          .map(this::hechoFromDto)
          .collectList()
          .block();

      coleccion.setHechos(hechos);

      ResultadoProvincia resultado = calculador.provinciaConMasHechos(coleccion);

      if (resultado != null) {
        this.repoProvincia.save(resultado);
      }
    });
  }

  @Override
  public void generarEstadisticasCategoria() {
    List<Hecho> hechos = this.webClient
        .get()
        .uri("/hechos")
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .map(this::hechoFromDto)
        .collectList()
        .block();

    CalculadorCategoria calculador = new CalculadorCategoria();

    ResultadoCategoria resultado = calculador.categoriaConMasHechos(hechos);

    if (resultado != null) {
      this.repoCategoria.save(resultado);
    }
  }

  @Override
  public void generarEstadisticasProvinciaPorCategoria(List<CategoriaDto> categorias) {
    List<Hecho> hechos = this.webClient
        .get()
        .uri("/hechos")
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .map(this::hechoFromDto)
        .collectList()
        .block();

    CalculadorProvinciaPorCategoria calculador = new CalculadorProvinciaPorCategoria();

    List<ResultadoProvinciaPorCategoria> resultados = new ArrayList<>();

    categorias.forEach(categoria -> {
      ResultadoProvinciaPorCategoria resultado = calculador.provinciaConMasHechos(hechos, categoria.getNombre());

      if (resultado != null) {
        resultados.add(resultado);
      }
    });

    this.repoProvinciaPorCategoria.saveAll(resultados);

  }

  @Override
  public void generarEstadisticasProvinciaParaTodasLasCategorias() {
    List<CategoriaDto> categoriasDto = this.webClient
        .get()
        .uri("/categorias")
        .retrieve()
        .bodyToFlux(CategoriaDto.class)
        .collectList()
        .block();

    if (categoriasDto != null) {
      this.generarEstadisticasProvinciaPorCategoria(categoriasDto);
    }
  }

  @Override
  public void generarEstadisticasHoraPorCategoria(List<CategoriaDto> categorias) {
    List<Hecho> hechos = this.webClient
        .get()
        .uri("/hechos")
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .map(this::hechoFromDto)
        .collectList()
        .block();

    CalculadorHoraPorCategoria calculador = new CalculadorHoraPorCategoria();

    List<ResultadoHoraPorCategoria> resultados = new ArrayList<>();

    categorias.forEach(categoria -> {
      ResultadoHoraPorCategoria resultado = calculador.horaConMasHechos(hechos, categoria.getNombre());

      if (resultado != null) {
        resultados.add(resultado);
      }
    });

    this.repoHoraPorCategoria.saveAll(resultados);

  }

  @Override
  public void generarEstadisticasHoraParaTodasLasCategorias() {
    List<CategoriaDto> categoriasDto = this.webClient
        .get()
        .uri("/categorias")
        .retrieve()
        .bodyToFlux(CategoriaDto.class)
        .collectList()
        .block();

    if (categoriasDto != null) {
      this.generarEstadisticasHoraPorCategoria(categoriasDto);
    }

  }

  @Override
  public void generarEstadisticasSpam() {
    List<SolicitudEliminacion> solicitudes = this.webClient
        .get()
        .uri("/solicitudes")
        .retrieve()
        .bodyToFlux(SolicitudEliminacionInputDto.class)
        .map(this::solicitudFromDto)
        .collectList()
        .block();

    CalculadorSpam calculador = new CalculadorSpam();

    if (solicitudes != null) {
      ResultadoSpam resultado = calculador.calcular(solicitudes);

      if (resultado != null) {
        this.repoSpam.save(resultado);
      }
    }

  }


  // EXPORTAR

  @Override
  public byte[] crearCsvCategoria(LocalDateTime fechaInicial, LocalDateTime fechaFinal) {

    List<ResultadoCategoria> resultados = this.repoCategoria.findResultadoCategoriasByTimestampBetween(fechaInicial, fechaFinal);

    ExportadorCategoria exportador = new ExportadorCategoria();

    byte[] csvBytes = exportador.exportar(resultados);

    return csvBytes;

  }

  @Override
  public byte[] crearCsvProvincia(LocalDateTime fechaInicial, LocalDateTime fechaFinal) {

    List<ResultadoProvincia> resultados = this.repoProvincia.findResultadoProvinciasByTimestampBetween(fechaInicial, fechaFinal);

    ExportadorProvincia exportador = new ExportadorProvincia();

    byte[] csvBytes = exportador.exportar(resultados);

    return csvBytes;

  }

  @Override
  public byte[] crearCsvSpam(LocalDateTime fechaInicial, LocalDateTime fechaFinal) {

    List<ResultadoSpam> resultados = this.repoSpam.findResultadoSpamsByTimestampBetween(fechaInicial, fechaFinal);

    ExportadorSpam exportador = new ExportadorSpam();

    byte[] csvBytes = exportador.exportar(resultados);

    return csvBytes;

  }

  @Override
  public byte[] crearCsvProvinciaPorCategoria(String categoria, LocalDateTime fechaInicial, LocalDateTime fechaFinal) {

    List<ResultadoProvinciaPorCategoria> resultados = this.repoProvinciaPorCategoria.findResultadoProvinciaPorCategoriasByCategoriaAndTimestampBetween(categoria, fechaInicial, fechaFinal);

    ExportadorProvinciaPorCategoria exportador = new ExportadorProvinciaPorCategoria();

    byte[] csvBytes = exportador.exportar(resultados);

    return csvBytes;

  }

  @Override
  public byte[] crearCsvHoraPorCategoria(String categoria, LocalDateTime fechaInicial, LocalDateTime fechaFinal) {

    List<ResultadoHoraPorCategoria> resultados = this.repoHoraPorCategoria.findResultadoHoraPorCategoriasByCategoriaAndTimestampBetween(categoria, fechaInicial, fechaFinal);

    ExportadorHoraPorCategoria exportador = new ExportadorHoraPorCategoria();

    byte[] csvBytes = exportador.exportar(resultados);

    return csvBytes;

  }


  // DTO CONVERTER / TRANSFORMER

  private Coleccion coleccionFromDto(ColeccionInputDTO coleccionInputDTO) {
    Coleccion coleccion = new Coleccion(coleccionInputDTO.getNombre());
    coleccion.setDescripcion(coleccionInputDTO.getDescripcion());
    coleccion.setId(coleccionInputDTO.getId());
    return coleccion;
  }

  private Hecho hechoFromDto(HechoInputDTO hechoDto) {
    Hecho hecho = new Hecho();
    hecho.setId(hechoDto.getId());
    hecho.setTitulo(hechoDto.getTitulo());

    if (hechoDto.getDescripcion() != null) {
      hecho.setDescripcion(hechoDto.getDescripcion());
    }

    if (hechoDto.getCategoria() != null) {
      hecho.setCategoria(new Categoria(hechoDto.getCategoria()));
    }

    Ubicacion ubicacion = new Ubicacion();
    ubicacion.setCoordenadas(new Coordenadas(hechoDto.getLatitud(), hechoDto.getLongitud()));
    if (hechoDto.getProvincia() != null) {
      ubicacion.setProvincia(hechoDto.getProvincia());
    }
    if (hechoDto.getLocalidad() != null) {
      ubicacion.setLocalidad(hechoDto.getLocalidad());
    }
    if (hechoDto.getCalle() != null && hechoDto.getAltura() != null) {
      ubicacion.setCalle(hechoDto.getCalle());
      ubicacion.setAltura(hechoDto.getAltura());
    }
    hecho.setUbicacion(ubicacion);

    hecho.setFechaAcontecimiento(hechoDto.getFechaAcontecimiento());
    hecho.setFechaDeCarga(hechoDto.getFechaDeCarga());
    hecho.setEstaEliminado(hechoDto.getEstaEliminado());

    return hecho;
  }

  private SolicitudEliminacion solicitudFromDto(SolicitudEliminacionInputDto soliDto) {
    SolicitudEliminacion solicitud = new SolicitudEliminacion();
    solicitud.setId(soliDto.getId());
    solicitud.setEsSpam(soliDto.getEsSpam());
    return solicitud;
  }
}
