package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuenteRepository;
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
  private IHechoService hechoService;

  @Override
  public Fuente buscarPorProxy(Proxy proxy) {
    return this.fuenteRepository.findByProxy(proxy);
  }

  @Override
  public List<HechoOutputDTO> importarSinEliminados(Proxy proxy) {
    Fuente fuente = this.fuenteRepository.findByProxy(proxy);
    List<Hecho> hechosEliminados = this.hechoService.buscarPorProxy(proxy);
    Set<String> idsEliminados = hechosEliminados.stream().map(Hecho::getId).collect(Collectors.toSet());
    List<HechoOutputDTO> hechos = fuente.importarHechos();

    hechos.removeIf(hecho -> idsEliminados.contains(hecho.getId()));

    return hechos;
  }

  @Override
  public Fuente buscarPorDireccion(String direccion) {
    return this.fuenteRepository.findByDireccion(direccion);
  }
}
