package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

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
import org.springframework.stereotype.Service;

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
  public List<HechoOutputDTO> importarSinEliminados(String proxyId) {
    Proxy proxy = this.proxyRepository.findById(proxyId).orElseThrow(() -> new RuntimeException("No se encontró el proxy con ID: " + proxyId));
    FuenteProxy fuente = this.fuenteRepository.findByProxy(proxy).orElseThrow(() -> new RuntimeException("No se encontro la fuente con Proxy ID: " + proxyId));

    //System.out.printf("\n\n\n\n\n\n\n\n\n\n\n                  %s             \n\n\n\n\n\n\n\n\n\n\n", fuente.getDireccionDeLaFuente());
    //System.out.printf("\n\n\n\n\n\n\n\n\n\n\nadios%shola\n\n\n\n\n\n\n\n\n\n\n", ((EstrategiaDesastresNaturales)fuente.getServicioDeImportacion()).getAccessTokenString());
    //System.out.printf("\n\n\n\n\n\n\n\n\n\n\nadios%shola\n\n\n\n\n\n\n\n\n\n\n",fuente.getProxy().getNombre());

    //List<Hecho> hechosEliminados = this.hechoService.buscarPorProxy(fuente.getProxy());
    //Set<String> idsEliminados = hechosEliminados.stream().map(Hecho::getId).collect(Collectors.toSet());
    List<HechoOutputDTO> hechos = fuente.importarHechos();

    //guardamos los hechos que no tenemos referencia
    hechos.forEach(hecho -> {
      Hecho hechoNuevo = this.hechoRepository.findHechoByProxyAndIdExterna(fuente.getProxy(), hecho.getId());
      if (hechoNuevo == null) {
        hechoNuevo = new Hecho();
        hechoNuevo.setTitulo(hecho.getTitulo());
        hechoNuevo.setIdExterna(hecho.getId());
        hechoNuevo.setProxy(fuente.getProxy());
        this.hechoRepository.save(hechoNuevo);
      }
      hecho.setId(hechoNuevo.getId());
    });

    //hechos.removeIf(hecho -> idsEliminados.contains(hecho.getId())); TODO ARMAR OTRA TABLA PARA HECHOS ELIMINADOS o columna eliminado booleana
    System.out.printf("\n\n\n\n\n\n\n\n\n\n\n%d\n\n\n\n\n\n\n\n\n\n\n",hechos.size());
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
