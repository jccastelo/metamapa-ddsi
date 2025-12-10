package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import static ar.edu.utn.frba.dds.fuenteproxy.models.repositories.specs.HechoSpecifications.categoriaNombreEquals;
import static ar.edu.utn.frba.dds.fuenteproxy.models.repositories.specs.HechoSpecifications.fechaAcontecimientoBetween;
import static ar.edu.utn.frba.dds.fuenteproxy.models.repositories.specs.HechoSpecifications.localidadEquals;
import static ar.edu.utn.frba.dds.fuenteproxy.models.repositories.specs.HechoSpecifications.provinciaEquals;
import static ar.edu.utn.frba.dds.fuenteproxy.models.repositories.specs.HechoSpecifications.proxyIdEquals;
import static org.springframework.data.jpa.domain.Specification.where;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.FiltroDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.HechoDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.ProxyDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.ubicacion.Ubicacion;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuenteRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IProxyRepository;
import ar.edu.utn.frba.dds.fuenteproxy.services.IHechoService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import ar.edu.utn.frba.dds.fuenteproxy.services.georef.ConversorCoordenadas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HechoService implements IHechoService {
  @Autowired
  IHechoRepository hechoRepository;
  @Autowired
  IFuenteRepository fuenteRepository;
  @Autowired
  IProxyRepository proxyRepository;
  @Autowired
  CacheFuenteService cacheFuenteService;

  @Autowired
  private ConversorCoordenadas conversorCoordenadas;

  @Override
  public List<HechoOutputDTO> obtenerHechos(FuenteProxy fuente, FiltroDto filtro) {

    Proxy proxy = fuente.getProxy();
    List<HechoOutputDTO> hechos;

    if (proxy.getNombre().equals("metamapa")) {

      hechos = fuente.importarHechos();

      //guardamos los hechos que no tenemos referencia para luego saber a que fuente proxy ir a buscarlo
      hechos.forEach(hecho -> {
        Hecho hechoNuevo = this.hechoRepository.findHechoByProxyAndIdExterna(fuente.getProxy(), hecho.getId());

        if (hechoNuevo == null) {
          hechoNuevo = new Hecho();
          hechoNuevo.setTitulo(hecho.getTitulo());
          hechoNuevo.setIdExterna(hecho.getId());
          hechoNuevo.setProxy(fuente.getProxy());
          hechoNuevo.setEstaEliminado(false);
          this.hechoRepository.save(hechoNuevo);
        }
        hecho.setId(hechoNuevo.getId());
      });
    } else {
      hechos = this.buscarHechosPorProxyYFiltros(
          proxy.getId(),
          filtro.getCategoria(),
          filtro.getFechaDesde(),
          filtro.getFechaHasta(),
          filtro.getProvincia(),
          filtro.getLocalidad()
      );
    }

    return hechos;
  }

  private List<HechoOutputDTO> buscarHechosPorProxyYFiltros(String proxyId,
                                                            String categoriaNombre,
                                                            LocalDateTime fechaDesde,
                                                            LocalDateTime fechaHasta,
                                                            String provincia,
                                                            String localidad) {
    var spec = where(proxyIdEquals(proxyId))
        .and(categoriaNombreEquals(categoriaNombre))
        .and(fechaAcontecimientoBetween(fechaDesde, fechaHasta))
        .and(provinciaEquals(provincia))
        .and(localidadEquals(localidad));

    return hechoRepository.findAll(spec).stream().map(this::hechoToDto).collect(Collectors.toList());
  }

  @Override
  public List<Hecho> buscarTodosLosEliminados() {
    return this.hechoRepository.findAll();
  }

  @Override
  public HechoDto eliminarHecho(HechoDto hechoDto) {

    Hecho hechoEliminado = this.hechoRepository.findById(hechoDto.getId()).orElse(null);

    if(hechoEliminado != null){
      hechoEliminado.setEstaEliminado(true);
      hechoDto.setEstaEliminado(true);
      hechoRepository.save(hechoEliminado);
    }
    return hechoDto;
  }

  @Override
  public HechoOutputDTO obtenerHecho(String hechoId) {
    Hecho hecho = this.hechoRepository.findById(hechoId).orElse(null);

    Proxy proxy = hecho.getProxy();

    Fuente fuente = fuenteRepository.findByProxy(proxy).orElse(null);

    HechoOutputDTO hechoDto = fuente.getEstrategia().obtenerHechoParticular(fuente.getDireccionDeLaFuente(), hecho.getIdExterna());

    hechoDto.setId(hecho.getId());

    hechoDto.setProxy(this.proxyToDto(proxy));

    return hechoDto;
  }

  @Override
  public List<Hecho> buscarPorProxy(Proxy proxy) {
    return this.hechoRepository.findByProxy(proxy);
  }

  @Override
  public void guardarTodos(List<HechoOutputDTO> hechos, Proxy proxy) {
    List<Hecho> hechosCreados = hechos.stream().map(this::hechoFromDto).collect(Collectors.toList());
    hechosCreados.forEach(h -> h.setProxy(proxy));

    try {
      this.conversorCoordenadas.setearProvincias(hechosCreados);
    } catch (Exception e) {
      throw new RuntimeException("Error al setear provincias desde Georef", e);
    }

    this.hechoRepository.saveAll(hechosCreados);
  }

  private ProxyDto proxyToDto(Proxy proxy) {
    return new ProxyDto(proxy.getId(), proxy.getNombre());
  }


  public Hecho buscarPorId(String id) {
    return this.hechoRepository.findById(id).orElse(null);
  }

  @Override
  public void completarUbicaciones() {

    List<Hecho> hechosSinProvincia = this.hechoRepository.findHechosByUbicacion_ProvinciaIsNull();

    try {
      this.conversorCoordenadas.setearProvincias(hechosSinProvincia);
    } catch (Exception e) {
      throw new RuntimeException("Error al setear provincias desde Georef", e);
    }

    this.hechoRepository.saveAll(hechosSinProvincia);
  }



  private HechoOutputDTO hechoToDto(Hecho hecho) {

    HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
    hechoOutputDTO.setId(hecho.getId());
    hechoOutputDTO.setTitulo(hecho.getTitulo());
    hechoOutputDTO.setDescripcion(hecho.getDescripcion());

    if (hecho.getCategoria() != null) {
      hechoOutputDTO.setCategoria(hecho.getCategoria());
    }

    hechoOutputDTO.setLatitud(hecho.getUbicacion().getCoordenadas().getLatitud());
    hechoOutputDTO.setLongitud(hecho.getUbicacion().getCoordenadas().getLongitud());

    if (hecho.getUbicacion().getProvincia() != null) {
      hechoOutputDTO.setProvincia(hecho.getUbicacion().getProvincia());
    }

    if (hecho.getUbicacion().getLocalidad() != null) {
      hechoOutputDTO.setLocalidad(hecho.getUbicacion().getLocalidad());
    }


    hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
    hechoOutputDTO.setFechaDeCarga(hecho.getFechaDeCarga());

    if (hecho.getProxy() != null) {
      var proxyDto = new ProxyDto();
      proxyDto.setId(hecho.getProxy().getId());
      proxyDto.setNombre(hecho.getProxy().getNombre());
      hechoOutputDTO.setProxy(proxyDto);
    }

    hechoOutputDTO.setEstaEliminado(hecho.getEstaEliminado());

    return hechoOutputDTO;
  }

  private Hecho hechoFromDto(HechoOutputDTO hechoDto) {
    Hecho hecho = new Hecho();
    hecho.setIdExterna(hechoDto.getId());
    hecho.setTitulo(hechoDto.getTitulo());
    hecho.setDescripcion(hechoDto.getDescripcion());
    hecho.setCategoria(hechoDto.getCategoria());
    hecho.setUbicacion(new Ubicacion(new Coordenadas(hechoDto.getLatitud(), hechoDto.getLongitud())));
    hecho.setFechaAcontecimiento(hechoDto.getFechaAcontecimiento());
    hecho.setFechaDeCarga(hechoDto.getFechaDeCarga());
    hecho.setEstaEliminado(false);
    return hecho;
  }
}
