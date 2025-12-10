package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaDesastresNaturales;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TipoFuenteEvaluator {

  @Autowired
  IFuenteRepository fuenteRepository;

  public boolean esDesastre(String fuenteId) {
    FuenteProxy fuente = fuenteRepository.findById(fuenteId).orElse(null);
    return (fuente.getServicioDeImportacion() instanceof EstrategiaDesastresNaturales);
  }
}
