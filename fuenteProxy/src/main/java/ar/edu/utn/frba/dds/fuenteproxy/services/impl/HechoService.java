package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.HechoDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.ProxyDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuenteRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IProxyRepository;
import ar.edu.utn.frba.dds.fuenteproxy.services.IHechoService;
import java.util.List;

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
    //Proxy proxy = this.proxyRepository.findProxyByNombre(hechoDto.getProxy().getNombre());
    //hechoEliminado.setProxy(proxy);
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
  public void guardarTodos(List<HechoDto> hechos) {

  }

  private ProxyDto proxyToDto(Proxy proxy) {
    return new ProxyDto(proxy.getId(), proxy.getNombre());
  }


  public Hecho buscarPorId(String id){return this.hechoRepository.findById(id).orElse(null);}
}
