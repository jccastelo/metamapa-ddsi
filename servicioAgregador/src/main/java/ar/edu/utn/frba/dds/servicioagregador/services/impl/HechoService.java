package ar.edu.utn.frba.dds.servicioagregador.services.impl;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Etiqueta;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia.TipoContenido;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteEstatica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ContribuyenteDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ProxyDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoDinamicoMapper;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoEstaticoMapper;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoProxyMapper;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.servicioagregador.services.IHechoService;
import ar.edu.utn.frba.dds.servicioagregador.services.fuenteFactory.FuenteFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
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
  public List<Hecho> obtenerHechosRecientes(Fuente fuente) {
    return fuente.importarHechosRecientes();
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
      hechoOutputDTO.setContribuyente(ContribuyenteDto.builder().nombre(contribuyente.getNombre()).apellido(contribuyente.getApellido()).fechaDeNacimiento(contribuyente.getFechaNacimiento()).build());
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
      case VIDEO -> "Video";
      case TEXTO -> "Texto";
      case AUDIO -> "Audio";
      case FOTO -> "Foto";
      default -> null;
    };
  }


  // COMPLETAR UBICACIONES CADA CIERTAS HS
  @Override
  public void completarUbicaciones() {

    List<Hecho> hechosSinProvincia = this.hechoRepository.findHechosByUbicacion_ProvinciaIsNull();

    FuenteEstatica fuenteEstatica = this.fuenteFactory.crearFuenteEstatica();
    fuenteEstatica.agregarProvincias(hechosSinProvincia);

    this.hechoRepository.saveAll(hechosSinProvincia);
  }

}