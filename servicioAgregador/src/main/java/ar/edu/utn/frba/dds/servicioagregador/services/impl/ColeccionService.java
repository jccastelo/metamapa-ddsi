package ar.edu.utn.frba.dds.servicioagregador.services.impl;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Categoria;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Coleccion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Etiqueta;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso.AlgoAbsoluta;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso.AlgoMayoriaSimple;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso.AlgoMultiplesMenciones;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso.IAlgoritmoDeConsenso;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia.TipoContenido;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.CriterioCategoria;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.CriterioDePertenencia;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.CriterioFecha;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.CriterioUbicacion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia.ICriterioDePertenencia;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.filtrosDeBusqueda.Filtrador;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.filtrosDeBusqueda.Filtro;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Archivo;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteDinamica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteEstatica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Proxy;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.modoDeNavegacion.ModoDeNavegacion;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.rangoFechas.RangoFechas;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Ubicacion;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ContribuyenteDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.FiltrosDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.FuenteDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ProxyDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.criteriosDePertenencia.CriterioDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.ColeccionOutputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IArchivoRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.ICategoriaRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IColeccionRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IEtiquetaRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IFuenteRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IProxyRepository;
import ar.edu.utn.frba.dds.servicioagregador.services.IColeccionService;
import ar.edu.utn.frba.dds.servicioagregador.services.IHechoService;
import ar.edu.utn.frba.dds.servicioagregador.services.fuenteFactory.FuenteFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;


import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ColeccionService implements IColeccionService {
  @Autowired
  private IHechoService hechoService;
  @Autowired
  private IColeccionRepository coleccionRepository;
  @Autowired
  private IHechoRepository hechoRepository;
  @Autowired
  private ICategoriaRepository categoriaRepository;
  @Autowired
  private IEtiquetaRepository etiquetaRepository;
  @Autowired
  private IFuenteRepository fuenteRepository;
  @Autowired
  private IArchivoRepository archivoRepository;
  @Autowired
  private IProxyRepository proxyRepository;


  @Autowired
  private FuenteFactory fuenteFactory;

  private final Filtrador filtrador = new Filtrador();


  @Override
  public ColeccionOutputDTO crearColeccion(ColeccionInputDTO coleccionDTO) {
    // Crea colección
    var coleccionCreada = new Coleccion(coleccionDTO.getNombre());
    coleccionCreada.setDescripcion(coleccionDTO.getDescripcion());

    // Crea criterio
    var criterioDePertenencia = new CriterioDePertenencia();
    coleccionDTO.getCriterios()
        .forEach(criterio -> criterioDePertenencia.agregarCriterio(this.mapearCriterio(criterio)));
    coleccionCreada.setCriterioDePertenencia(criterioDePertenencia);

    // Encuentra y agrega las fuentes
    coleccionDTO.getFuentes()
        .stream()
        .map(this::mapearFuente)
        .forEach(f -> {
          this.fuenteRepository.save(f);
          coleccionCreada.agregarFuente(f);
        });

    // Carga los hechos de las fuentes
    coleccionCreada.agregarHechosDeFuente();

    // Guarda en sus repos y retorna el dto
    hechoRepository.saveAll(coleccionCreada.getHechosInternos());

    coleccionCreada.setAlgoritmoDeConsenso(this.mapearAlgoConsenso(coleccionDTO.getAlgoritmoConsenso()));
    coleccionCreada.actualizarCantidadDeHechos();

    this.coleccionRepository.save(coleccionCreada);
    return this.coleccionOutputDto(coleccionCreada);
  }

  @Override
  public ColeccionOutputDTO obtenerColeccionPorId(String id) {
    return this.coleccionOutputDto(this.wrFindColeccionById(id));
  }

  @Override
  public List<HechoOutputDTO> obtenerHechosDeColeccionPorId(String id,Integer page, Integer size) {
    List<Hecho> pagina = paginar(this.wrFindColeccionById(id)
        .getHechos(), page, size);
    return hechosToDto(pagina);
  }

  public List<HechoOutputDTO> obtenerHechosDeColeccionPorIdPorModo(String id, String modoNavegacion,Integer page, Integer size) {
    ModoDeNavegacion modo = this.mapearModoNavegacion(modoNavegacion);

    List<Hecho> pagina = paginar(this.wrFindColeccionById(id)
        .obtenerHechos(modo), page, size);

    return hechosToDto(pagina);
  }

  public List<ColeccionOutputDTO> obtenerTodasLasColecciones() {
    return this.wrFindAll()
        .stream()
        .map(this::coleccionOutputDto)
        .collect(Collectors.toList());
  }

  @Transactional
  @Modifying
  public void borrarColeccion(String coleccionId) {
    this.coleccionRepository.deleteColeccionById(coleccionId);
  }

  public ColeccionOutputDTO editarColeccion(String id, ColeccionInputDTO coleccionDTO) {
    var coleccion = this.wrFindColeccionById(id);

    coleccion.setTitulo(coleccionDTO.getNombre());
    coleccion.setDescripcion(coleccionDTO.getDescripcion());

    var criterioDePertenencia = new CriterioDePertenencia();
    coleccionDTO.getCriterios()
        .forEach(criterio -> criterioDePertenencia.agregarCriterio(this.mapearCriterio(criterio)));
    coleccion.setCriterioDePertenencia(criterioDePertenencia);

    coleccion.setFuentes(coleccionDTO.getFuentes()
        .stream()
        .map(this::mapearFuente)
        .collect(Collectors.toList())
    );

    coleccion.setAlgoritmoDeConsenso(this.mapearAlgoConsenso(coleccionDTO.getAlgoritmoConsenso()));

    coleccion.actualizarUltimaModificacion(); //todo revisar si todo ok esta linea

    this.coleccionRepository.save(coleccion);
    return coleccionOutputDto(coleccion);
  }

  public List<HechoOutputDTO> obtenerHechosDeColeccionPorIdFiltrados(String coleccionId, FiltrosDto filtrosDto, Integer page, Integer size) {
    var coleccion = this.wrFindColeccionById(coleccionId);
    var filtro = this.filtroFromDto(filtrosDto);
    List<Hecho> hechosFiltrados = this.filtrador.filtrar(coleccion, filtro);

    List<Hecho> pagina = paginar(hechosFiltrados, page, size);

    return hechosToDto(pagina);
  }

  public List<HechoOutputDTO> obtenerHechosDeColeccionPorIdFiltradosPorModo(String coleccionId, FiltrosDto filtrosDto, String modoNavegacion, Integer page, Integer size) {
    var coleccion = this.wrFindColeccionById(coleccionId);
    var filtro = this.filtroFromDto(filtrosDto);
    var modo = this.mapearModoNavegacion(modoNavegacion);
    List<Hecho> hechos = coleccion.obtenerHechos(modo);
    List<Hecho> hechosFiltrados = this.filtrador.filtrar(hechos, filtro);

    List<Hecho> pagina = paginar(hechosFiltrados, page, size);

    return hechosToDto(pagina);
  }

  private Filtro filtroFromDto(FiltrosDto filtrosDto) {
    Filtro filtro = new Filtro();

    if (filtrosDto.getCategoria() != null) {
      filtro.setCategoria(this.categoriaRepository.findCategoriaById(filtrosDto.getCategoria())); //TODO-> usar mejor un id?
    }

    if (filtrosDto.getEtiquetasId() != null) {
      filtrosDto.getEtiquetasId().forEach(etiquetaId -> {
        var etiqueta = this.etiquetaRepository.findEtiquetaById(etiquetaId);
        filtro.agregarEtiqueta(etiqueta);
      });
    }

    if ((filtrosDto.getProvincia() != null) || (filtrosDto.getLocalidad() != null)) {

      Ubicacion ubi = new Ubicacion();

      if (filtrosDto.getProvincia() != null) {
        ubi.setProvincia(URLDecoder.decode(filtrosDto.getProvincia(), StandardCharsets.UTF_8));
      }

      if (filtrosDto.getLocalidad() != null) {
        ubi.setLocalidad(URLDecoder.decode(filtrosDto.getLocalidad(), StandardCharsets.UTF_8));
      }

      filtro.setUbicacion(ubi);
    }

    if ((filtrosDto.getFechaAcontecimientoDesde() != null) && (filtrosDto.getFechaAcontecimientoHasta() != null)) {
      filtro.setRangoFechasAcontecimiento(new RangoFechas(filtrosDto.getFechaAcontecimientoDesde(), filtrosDto.getFechaAcontecimientoHasta()));
    }

    if ((filtrosDto.getFechaDeCargaDesde() != null && filtrosDto.getFechaDeCargaHasta() != null)) {
      filtro.setRangoFechasCarga(new RangoFechas(filtrosDto.getFechaDeCargaDesde(), filtrosDto.getFechaDeCargaHasta()));
    }
    return filtro;
  }

  public List<String> obtenerEtiquetas(String idColeccion){
    return etiquetaRepository.obtenerEtiquetasPorColeccion(idColeccion);
  }






  // WRAPPERS PROXY

  private List<Coleccion> wrFindAll() {
    List<Coleccion> colecciones = this.coleccionRepository.findAll();

    colecciones.forEach(coleccion -> {
      coleccion.getFuentes().forEach(fuente -> {
        if (fuente instanceof FuenteProxy) {
          this.fuenteFactory.setearFuenteProxyAdapter((FuenteProxy) fuente);
        }
      });
    });

    return colecciones;
  }

  private Coleccion wrFindColeccionById(String id) {
    Coleccion coleccion = this.coleccionRepository.findColeccionById(id);

    coleccion.getFuentes().forEach(fuente -> {
      if (fuente instanceof FuenteProxy) {
        this.fuenteFactory.setearFuenteProxyAdapter((FuenteProxy) fuente);
      }
    });

    return coleccion;
  }


  // COLECCION -> OUTPUT DTO
  private ColeccionOutputDTO coleccionOutputDto(Coleccion coleccion) {
    try {
      ColeccionOutputDTO coleccionOutputDTO = new ColeccionOutputDTO();
      coleccionOutputDTO.setId(coleccion.getId());
      coleccionOutputDTO.setNombre(coleccion.getTitulo());
      coleccionOutputDTO.setDescripcion(coleccion.getDescripcion());
      coleccionOutputDTO.setCriterios(this.criteriosToDto(coleccion.getCriterioDePertenencia()));
      coleccionOutputDTO.setFuentes(this.fuentesToDto(coleccion.getFuentes()));
      coleccionOutputDTO.setAlgoritmoConsenso(this.algoritmoToDto(coleccion.getAlgoritmoDeConsenso()));
      coleccionOutputDTO.setTamanio(coleccion.getCantidadDeHechos());
      return coleccionOutputDTO;
    } catch (Exception e) {
      throw new RuntimeException("Error obteniendo coleccion", e);
    }
  }

  private List<CriterioDto> criteriosToDto(CriterioDePertenencia criterioDePertenencia) {
    List<CriterioDto> criteriosDto = new ArrayList<>();
    for (ICriterioDePertenencia criterio : criterioDePertenencia.getCriterios()) {
      CriterioDto criterioDto = new CriterioDto();
      if (criterio instanceof CriterioCategoria criterioCat) {
        criterioDto.setCategoria(criterioCat.getCategoria().getNombre());
        criterioDto.setTipo("categoria");
        criteriosDto.add(criterioDto);
      } else if (criterio instanceof CriterioFecha criterioFecha) {
        criterioDto.setTipo("fecha");
        criterioDto.setFechaInicial(criterioFecha.getRangoFechas().getFechaInicial());
        criterioDto.setFechaFinal(criterioFecha.getRangoFechas().getFechaInicial());
        criteriosDto.add(criterioDto);
      } else if (criterio instanceof CriterioUbicacion criterioUbicacion) {
        criterioDto.setTipo("ubicacion");

        if (criterioUbicacion.getProvincia() != null) {
          criterioDto.setProvincia(criterioUbicacion.getProvincia());
        }

        if (criterioUbicacion.getLocalidad() != null) {
          criterioDto.setLocalidad(criterioUbicacion.getLocalidad());
        }

        criteriosDto.add(criterioDto);
      } else {
        throw new IllegalArgumentException("Formato de criterio incorrecto.");
      }
    }
    return criteriosDto;
  }

  private List<FuenteDTO> fuentesToDto(List<Fuente> fuentes) {
    return fuentes
        .stream()
        .map(this::fuenteToDto)
        .collect(Collectors.toList());
  }

  private FuenteDTO fuenteToDto(Fuente fuente) {
    FuenteDTO fuenteDto = new FuenteDTO();
    fuenteDto.setId(fuente.getId());
    fuenteDto.setTipo(fuente.getTipo());
    if (fuente instanceof FuenteEstatica && ((FuenteEstatica) fuente).getArchivo() != null) {
      var archivoDto = new ArchivoDto();
      archivoDto.setId(((FuenteEstatica) fuente).getArchivo().getId());
      archivoDto.setNombre(((FuenteEstatica) fuente).getArchivo().getNombre());
      fuenteDto.setArchivo(archivoDto);
    } else if (fuente instanceof FuenteProxy) {
      ProxyDto proxyDto = new ProxyDto();
      proxyDto.setId(((FuenteProxy) fuente).getProxy().getId());
      proxyDto.setNombre(((FuenteProxy) fuente).getProxy().getNombre());
      fuenteDto.setProxy(proxyDto);
    }
    return fuenteDto;
  }

  private List<HechoOutputDTO> hechosToDto(List<Hecho> hechos) {
    return hechos.stream().map(this::hechoToDto).collect(Collectors.toList());
  }

  private HechoOutputDTO hechoToDto(Hecho hecho) {
    HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
    hechoOutputDTO.setId(hecho.getId());
    hechoOutputDTO.setTitulo(hecho.getTitulo());
    hechoOutputDTO.setDescripcion(hecho.getDescripcion());

    if (hecho.getCategoria() != null) {
      hechoOutputDTO.setCategoria(hecho.getCategoria().getNombre());
    }

    hechoOutputDTO.setLatitud(hecho.getUbicacion().getLatitud());
    hechoOutputDTO.setLongitud(hecho.getUbicacion().getLongitud());

    if (hecho.getUbicacion().getProvincia() != null) {
      hechoOutputDTO.setProvincia(hecho.getUbicacion().getProvincia());
    }

    if (hecho.getUbicacion().getLocalidad() != null) {
      hechoOutputDTO.setLocalidad(hecho.getUbicacion().getLocalidad());
    }

    if (hecho.getUbicacion().getCalle() != null && hecho.getUbicacion().getAltura() != null) {
      hechoOutputDTO.setCalle(hecho.getUbicacion().getCalle());
      hechoOutputDTO.setAltura(hecho.getUbicacion().getAltura());
    }

    hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
    hechoOutputDTO.setFechaDeCarga(hecho.getFechaDeCarga());

    if (hecho.getEtiquetas() != null) {
      hechoOutputDTO.setEtiquetasId(hecho.getEtiquetas().stream().map(Etiqueta::getId).collect(Collectors.toList()));
    }

    if (hecho.getArchivoOrigen() != null) {
      var archivoDto = new ArchivoDto();
      archivoDto.setId(hecho.getArchivoOrigen().getId());
      archivoDto.setNombre(hecho.getArchivoOrigen().getNombre());
      hechoOutputDTO.setArchivoOrigen(archivoDto);
    }

    if (hecho.getContribuyente() != null) {
      var contribuyente = hecho.getContribuyente();
      hechoOutputDTO.setContribuyente(ContribuyenteDto
          .builder()
          .id(contribuyente.getId())
          .nombre(contribuyente.getNombre())
          .apellido(contribuyente.getApellido())
          .fechaDeNacimiento(contribuyente.getFechaNacimiento())
          .build());
    }

    if (hecho.getProxy() != null) {
      var proxyDto = new ProxyDto();
      proxyDto.setId(hecho.getProxy().getId());
      proxyDto.setNombre(hecho.getProxy().getNombre());
      hechoOutputDTO.setProxy(proxyDto);
    }

    if (hecho.getContenidoMultimedia() != null && !hecho.getContenidoMultimedia().isEmpty()) {
      hechoOutputDTO.setContenidoMultimedia(new ArrayList<>());
      hecho.getContenidoMultimedia().forEach(contenidoMultimedia -> {
        var multimediaDto = new ContenidoMultimediaDto();
        multimediaDto.setId(contenidoMultimedia.getId());
        multimediaDto.setPath(contenidoMultimedia.getPath());
        multimediaDto.setDescripcion(contenidoMultimedia.getDescripcion());
        multimediaDto.setTipoContenido(this.tipoContenidoToDto(contenidoMultimedia.getTipoContenido()));
        hechoOutputDTO.getContenidoMultimedia().add(multimediaDto);
      });
    }

    if (hecho.getOrigen() != null) {
      hechoOutputDTO.setOrigen(this.origenToString(hecho.getOrigen()));
    }

    hechoOutputDTO.setEstaEliminado(hecho.getEstaEliminado());

    return hechoOutputDTO;
  }

  private String algoritmoToDto(IAlgoritmoDeConsenso algoritmoDeConsenso) {
    if (algoritmoDeConsenso == null) {
      return null;
    } else if (algoritmoDeConsenso instanceof AlgoMultiplesMenciones) {
      return "multiples_menciones";
    } else if (algoritmoDeConsenso instanceof AlgoMayoriaSimple) {
      return "mayoria_simple";
    } else if (algoritmoDeConsenso instanceof AlgoAbsoluta) {
      return "absoluta";
    }
    return null;
  }

  private String origenToString(Origen origen) {
    return switch (origen) {
      case MANUAL -> "MANUAL";
      case DATASET -> "DATASET";
      case CONTRIBUYENTE -> "CONTRIBUYENTE";
      default -> "";
    };
  }

  private String tipoContenidoToDto(TipoContenido tipoContenido) {

    return switch (tipoContenido) {
      case VIDEO -> "VIDEO";
      case TEXTO -> "TEXTO";
      case AUDIO -> "AUDIO";
      case FOTO -> "FOTO";
      default -> "";
    };
  }

  private ModoDeNavegacion mapearModoNavegacion(String modo) {
    return switch (modo) {
      case "CURADA" -> ModoDeNavegacion.CURADA;
      case "IRRESTRICTA" -> ModoDeNavegacion.IRRESTRICTA;
      default -> null;
    };
  }

  // PAGINACION MANUAL(Al filtrar en memoria no podemos usar los filtros del jpa)
  private <T> List<T> paginar(List<T> lista, int page, int size) {
    int fromIndex = page * size;
    if (fromIndex >= lista.size()) return List.of();

    int toIndex = Math.min(fromIndex + size, lista.size());
    return lista.subList(fromIndex, toIndex);
  }

  // INPUT DTO -> COLECCION
  private ICriterioDePertenencia mapearCriterio(CriterioDto criterioDTO) {
    if ("categoria".equals(criterioDTO.getTipo())) {
      return new CriterioCategoria(this.categoriaRepository.findByNombre(criterioDTO.getCategoria())
          .orElseGet(() -> new Categoria(criterioDTO.getCategoria())));
    } else if ("fecha".equals(criterioDTO.getTipo())) {
      return new CriterioFecha(criterioDTO.getFechaInicial(),
          criterioDTO.getFechaFinal());
    } else if ("ubicacion".equals(criterioDTO.getTipo())) {
      Ubicacion ubicacion = new Ubicacion();

      if (criterioDTO.getProvincia() != null) {
        ubicacion.setProvincia(criterioDTO.getProvincia());
      }
      if (criterioDTO.getLocalidad() != null) {
        ubicacion.setLocalidad(criterioDTO.getLocalidad());
      }
      return new CriterioUbicacion(ubicacion);
    } else {
      throw new IllegalArgumentException("Formato de criterio incorrecto.");
    }
  }

  private Fuente mapearFuente(FuenteDTO dto) {
    switch (dto.getTipo()) {
      case "estatica":
        FuenteEstatica fuenteEstatica;
        if (dto.getArchivo() != null) {
          Archivo archivo = archivoRepository.findById(dto.getArchivo().getId())
              .orElseGet(() -> archivoRepository.save(new Archivo(dto.getArchivo().getId(), dto.getArchivo().getNombre())));

          fuenteEstatica = fuenteRepository.findByArchivo(archivo)
              .orElseGet(() -> fuenteFactory.crearFuenteEstatica(archivo));

          this.fuenteFactory.setearFuenteEstaticaAdapter(fuenteEstatica);

        } else {
          fuenteEstatica = fuenteFactory.crearFuenteEstatica();
        }
        return fuenteEstatica;
      case "dinamica":
        FuenteDinamica fuenteDinamica = this.fuenteRepository.findFuenteByTipo("dinamica")
            .orElseGet(() -> fuenteFactory.crearFuenteDinamica());

        this.fuenteFactory.setearFuenteDinamicaAdapter(fuenteDinamica);

        return fuenteDinamica;
      case "proxy":
        FuenteProxy fuenteProxy;
        Proxy proxy = proxyRepository.findById(dto.getProxy().getId())
            .orElseGet(() -> proxyRepository.save(new Proxy(dto.getProxy().getId(), dto.getProxy().getNombre())));

        fuenteProxy = fuenteRepository.findByProxy(proxy)
            .orElseGet(() -> fuenteFactory.crearFuenteProxy(proxy));

        this.fuenteFactory.setearFuenteProxyAdapter(fuenteProxy);

        return fuenteProxy;

      default:
        throw new IllegalArgumentException("Tipo de fuente invalido");
    }
  }

  private IAlgoritmoDeConsenso mapearAlgoConsenso(String consenso) {
    if (consenso == null) {
      return null;
    }
    return switch (consenso) {
      case "multiples_menciones" -> new AlgoMultiplesMenciones();
      case "mayoria_simple" -> new AlgoMayoriaSimple();
      case "absoluta" -> new AlgoAbsoluta();
      default -> null;
    };
  }




  // REFRESCO COLECCIONES CADA 1 HORA
  @Override
  public Mono<Void> refrescarColecciones() {

    this.refrescarPorCriterios();

    refrescarEn(fuenteFactory.crearFuenteDinamica());
    refrescarEn(fuenteFactory.crearFuenteEstatica());

    return Mono.empty();
  }

  private void refrescarEn(Fuente fuente) {
    List<Hecho> hechosActualizados = this.hechoService.obtenerHechosRecientes(fuente);
    this.hechoRepository.saveAll(hechosActualizados);
    this.coleccionRepository.findColeccionsByFuentesContains(List.of(fuente)) //TODO capaz se puede mejorar(ojala)
        .forEach(coleccion -> {
          if (hechosActualizados != null) {
            hechosActualizados.forEach(coleccion::agregarHecho);
            coleccion.actualizarUltimaModificacion();
            coleccion.actualizarCantidadDeHechos();
            this.coleccionRepository.save(coleccion);
          }
        });
  }

  private void refrescarPorCriterios() {
    this.coleccionRepository.findColeccionsByCriterioDePertenencia_FueModificado(true)
        .forEach(coleccion -> {
          coleccion.revalidarPorCriterio();
          coleccion.actualizarUltimaModificacion();
          coleccion.actualizarCantidadDeHechos();
          this.coleccionRepository.save(coleccion);
        });
  }


  // CONSENSUAR COLECCIONES CADA CIERTAS HS
  @Override
  public void consensuarColecciones(LocalDateTime fecha) {
    this.coleccionRepository.findColeccionsByUltimaModificacionIsAfter(fecha)
        .forEach(coleccion -> {
          coleccion.consensuarHechos();
          this.coleccionRepository.save(coleccion);
        });
  }

  public void consensuar(String id) {
    Coleccion coleccion = this.wrFindColeccionById(id);
    coleccion.consensuarHechos();
    List<Hecho> hechosConsensuados = coleccion.getHechosConsensuados();

//    hechosConsensuados.forEach(hecho -> {
//      if (hecho.getFuente().getTipo().equals("proxy")) {
//        hecho.setId(UUID.randomUUID().toString());
//        //this.hechoRepository.save(hecho);
//      }
//    });
    this.hechoRepository.saveAll(hechosConsensuados);
    this.coleccionRepository.save(coleccion);
  }

}

