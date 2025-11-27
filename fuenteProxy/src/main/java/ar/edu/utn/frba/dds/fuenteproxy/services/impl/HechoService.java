package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.HechoDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.ProxyDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuenteRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IProxyRepository;
import ar.edu.utn.frba.dds.fuenteproxy.services.IHechoService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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

  @Override
  public List<HechoOutputDTO> obtenerHechos(FuenteProxy fuente) {
    Proxy proxy = fuente.getProxy();
    if (proxy.getNombre().equals("metamapa")) {
      return fuente.importarHechos();
    } else {
      return this.cacheFuenteService.importarHechos(fuente.getId());
    }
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


  public Hecho buscarPorId(String id) {
    return this.hechoRepository.findById(id).orElse(null);
  }



  private HechoOutputDTO hechoToDto(Hecho hecho) {

    HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
    hechoOutputDTO.setId(hecho.getId());
    hechoOutputDTO.setTitulo(hecho.getTitulo());
    hechoOutputDTO.setDescripcion(hecho.getDescripcion());

    if (hecho.getCategoria() != null) {
      hechoOutputDTO.setCategoria(hecho.getCategoria().getNombre());
    }

    hechoOutputDTO.setLatitud(hecho.getUbicacion().getCoordenadas().getLatitud());
    hechoOutputDTO.setLongitud(hecho.getUbicacion().getCoordenadas().getLongitud());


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

    if (hecho.getProxy() != null) {
      var proxyDto = new ProxyDto();
      proxyDto.setId(hecho.getProxy().getId());
      proxyDto.setNombre(hecho.getProxy().getNombre());
      hechoOutputDTO.setProxy(proxyDto);
    }

    hechoOutputDTO.setEstaEliminado(hecho.getEstaEliminado());

    return hechoOutputDTO;
  }
}
