package ar.edu.utn.frba.dds.servicioagregador.services.impl;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Categoria;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Etiqueta;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia.ContenidoMultimedia;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia.TipoContenido;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteEstatica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.ubicacion.Ubicacion;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ContribuyenteDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ProxyDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoDinamicoMapper;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoEstaticoMapper;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoProxyMapper;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.ICategoriaRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IContribuyenteRepository;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.servicioagregador.services.IHechoService;
import ar.edu.utn.frba.dds.servicioagregador.services.INormalizadorService;
import ar.edu.utn.frba.dds.servicioagregador.services.fuenteFactory.FuenteFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class HechoService implements IHechoService {
  @Autowired
  private IHechoRepository hechoRepository;
  @Autowired
  private HechoEstaticoMapper hechoEstaticoMapper;
  @Autowired
  private HechoDinamicoMapper hechoDinamicoMapper;
  @Autowired
  private HechoProxyMapper hechoProxyMapper;
  @Autowired
  private FuenteFactory fuenteFactory;
  @Autowired
  private ICategoriaRepository categoriaRepository;
  @Autowired
  private IContribuyenteRepository contribuyenteRepository;
  @Autowired
  private INormalizadorService normalizadorService;

  @Override
  public List<HechoOutputDTO> obtenerTodosLosHechos() {
    return hechoRepository.findAll().stream().map(this::hechoToDto).collect(Collectors.toList());
  }

  public HechoOutputDTO obtenerHechoById(String id) {
    return hechoRepository.findById(id).map(this::hechoToDto).orElse(null);
  }

  @Override
  public List<HechoOutputDTO> obtenerHechosDeFuente(Fuente fuente) {
    return fuente.importarHechos().stream().map(this::hechoToDto).collect(Collectors.toList());
  }

  @Override
  public List<Hecho> obtenerHechosRecientes(Fuente fuente, LocalDateTime fecha) {
    return fuente.importarHechosRecientes(fecha);
  }

  @Override
  public HechoOutputDTO editarHecho(String id, HechoInputDTO hechoDto) {

    Hecho hecho = this.hechoRepository.findHechoById(id);

    if (!hecho.getFuente().getTipo().equals("dinamica")) {
      throw new RuntimeException("No se puede editar un hecho que no sea dinámico");
    }

    if (hechoDto.getTitulo() != null) {
      hecho.setTitulo(hechoDto.getTitulo());
    }

    if (hechoDto.getDescripcion() != null) {
      hecho.setDescripcion(hechoDto.getDescripcion());
    }

    if (hechoDto.getCategoria() != null) {
      var categoriaStr = this.normalizadorService.normalizarCategoria(hechoDto.getCategoria());
      Categoria categoria = this.categoriaRepository.findByNombre(categoriaStr).orElse(null);
      if (categoria != null) {
        hecho.setCategoria(categoria);
      }
    }

    Ubicacion ubicacion = new Ubicacion();

    if (hechoDto.getLatitud() != null && hechoDto.getLongitud() != null) {
      ubicacion.setCoordenadas(new Coordenadas(hechoDto.getLatitud(), hechoDto.getLongitud()));
      hecho.setUbicacion(ubicacion);
    }

    if (hechoDto.getProvincia() != null) {
      ubicacion.setProvincia(this.normalizadorService.normalizarProvincia(hechoDto.getProvincia()));
    }

    if (hechoDto.getLocalidad() != null) {
      ubicacion.setLocalidad(this.normalizadorService.normalizarLocalidad(hechoDto.getLocalidad()));
    }

    if (hechoDto.getCalle() != null && hechoDto.getAltura() != null) {
      ubicacion.setCalle(hechoDto.getCalle());
      ubicacion.setAltura(hechoDto.getAltura());
    }

    if (hechoDto.getFechaAcontecimiento() != null) {
      hecho.setFechaAcontecimiento(hechoDto.getFechaAcontecimiento());
    }

    if (hechoDto.getFechaDeCarga() != null) {
      hecho.setFechaDeCarga(hechoDto.getFechaDeCarga());
    }

    if (hechoDto.getOrigen() != null) {
      hecho.setOrigen(this.matchearOrigen(hechoDto.getOrigen()));
    }

    if (hechoDto.getContribuyente() != null) {
      Contribuyente contribuyente = this.contribuyenteRepository.findById(hechoDto.getContribuyente().getId()).orElse(new Contribuyente());
      if (contribuyente.getId() == null) {
        contribuyente.setId(hechoDto.getContribuyente().getId());
        contribuyente.setNombre(hechoDto.getContribuyente().getNombre());
        contribuyente.setApellido(hechoDto.getContribuyente().getApellido());
        contribuyente.setFechaNacimiento(hechoDto.getContribuyente().getFechaDeNacimiento());
        this.contribuyenteRepository.save(contribuyente);
      }

      hecho.setContribuyente(contribuyente);
    }

    if (hechoDto.getContenidoMultimedia() != null) {
      hecho.setContenidoMultimedia(
          hechoDto.getContenidoMultimedia().stream()
              .map(dto -> {
                ContenidoMultimedia cm = new ContenidoMultimedia();
                cm.setId(dto.getId());
                cm.setPath(dto.getPath());
                cm.setDescripcion(dto.getDescripcion());
                cm.setTipoContenido(this.tipoContenidoFromDto(dto.getTipoContenido()));
                return cm;
              }).collect(Collectors.toList())
      );
    }

    hecho.setEstaEliminado(hechoDto.getEstaEliminado());

    this.hechoRepository.save(hecho);
    return this.hechoToDto(hecho);
  }


  @Override
  public List<HechoOutputDTO> getHechosCargaReciente() {
    return this.hechoRepository
        .findTop3ByOrderByFechaDeCargaDesc()
        .stream()
        //.limit(topN)
        .map(this::hechoToDto)
        .collect(Collectors.toList());
  }

  @Override
  public List<HechoOutputDTO> getHechosAcontecimientoReciente() {
    return this.hechoRepository
        .findTop3ByOrderByFechaAcontecimientoDesc()
        .stream()
        //.limit(topN)
        .map(this::hechoToDto)
        .collect(Collectors.toList());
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

//    if (hecho.getEtiquetas() != null) {
//      hechoOutputDTO.setEtiquetasId(hecho.getEtiquetas().stream().map(Etiqueta::getId).collect(Collectors.toList()));
//    }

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

  private Origen matchearOrigen(String origen) {
    return switch (origen) {
      case "MANUAL" -> Origen.MANUAL;
      case "DATASET" -> Origen.DATASET;
      case "CONTRIBUYENTE" -> Origen.CONTRIBUYENTE;
      default -> null;
    };
  }

  private TipoContenido tipoContenidoFromDto(String tipoContenido) {
    return switch (tipoContenido) {
      case "VIDEO" -> TipoContenido.VIDEO;
      case "TEXTO" -> TipoContenido.TEXTO;
      case "AUDIO" -> TipoContenido.AUDIO;
      case "FOTO" -> TipoContenido.FOTO;
      default -> null;
    };
  }


  // COMPLETAR UBICACIONES CADA CIERTAS HS
  @Override
  @Transactional
  public void completarUbicaciones() {

    List<Hecho> hechosSinProvincia = this.hechoRepository.findHechosByUbicacion_ProvinciaIsNull();

    FuenteEstatica fuenteEstatica = this.fuenteFactory.crearFuenteEstatica();
    fuenteEstatica.agregarProvincias(hechosSinProvincia);

    this.hechoRepository.saveAll(hechosSinProvincia);
  }

}