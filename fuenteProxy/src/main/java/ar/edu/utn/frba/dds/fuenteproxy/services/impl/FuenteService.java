package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import static org.springframework.data.jpa.domain.Specification.where;
import static ar.edu.utn.frba.dds.fuenteproxy.models.repositories.specs.HechoSpecifications.*;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.FiltroDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.ProxyDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaDesastresNaturales;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuenteRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IProxyRepository;
import ar.edu.utn.frba.dds.fuenteproxy.services.IFuenteService;

import ar.edu.utn.frba.dds.fuenteproxy.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class FuenteService implements IFuenteService {
  @Autowired
  private IFuenteRepository fuenteRepository;
  @Autowired
  private IProxyRepository proxyRepository;
  @Autowired
  private IHechoService hechoService;
  @Autowired
  private IHechoRepository hechoRepository;
  @Autowired
  private CacheFuenteService cacheFuenteService;

  public Fuente buscarPorId(String id) {
    return this.fuenteRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontró la fuente con ID: " + id));
  }

  @Override
  public Fuente buscarPorProxy(Proxy proxy) {
    return this.fuenteRepository.findByProxy(proxy).orElse(null);
  }
  @Override
  public List<ProxyDto> obtenerTodosLosProxies() {
    return this.proxyRepository.findAll().stream().map(this::proxyToDto).collect(Collectors.toList());
  }

  @Override
  public List<HechoOutputDTO> importarSinEliminados(String proxyId, FiltroDto filtro) {

    FuenteProxy fuente = this.fuenteRepository.findByProxyId(proxyId).orElseThrow(() -> new RuntimeException("No se encontro la fuente con Proxy ID: " + proxyId));

    List<HechoOutputDTO> hechos = hechoService.obtenerHechos(fuente, filtro);

    hechos.removeIf(HechoOutputDTO::getEstaEliminado);
    return hechos;
  }

  @Override
  public Fuente buscarPorDireccion(String direccion) {
    return this.fuenteRepository.findByDireccionDelaFuente(direccion);
  }

  private ProxyDto proxyToDto(Proxy proxy) {
    ProxyDto proxyDto = new ProxyDto();
    proxyDto.setId(proxy.getId());
    proxyDto.setNombre(proxy.getNombre());
    return proxyDto;
  }
}
