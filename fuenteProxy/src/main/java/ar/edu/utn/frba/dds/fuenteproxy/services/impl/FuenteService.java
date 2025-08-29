package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuentesRepository;
import ar.edu.utn.frba.dds.fuenteproxy.services.IFuenteService;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FuenteService implements IFuenteService {
  @Autowired
  private IFuentesRepository repositorioDeFuentes;
  public Fuente buscarPorID(Long id){
    return repositorioDeFuentes.findById(id);
  }

  @Override
  public Fuente buscarPorDireccion(String direccion) {
    return repositorioDeFuentes.findByDireccion(direccion);
  }
}
