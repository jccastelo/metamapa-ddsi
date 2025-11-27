package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaDesastresNaturales;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuenteRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.impl.FuenteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class CacheFuenteService {
  @Autowired
  public TipoFuenteEvaluator tipoFuenteEvaluator;

  @Autowired
  public IFuenteRepository fuenteRepository;

  @Cacheable(
      value = "hechosDesastres",
      key = "#fuenteId"/*,
      condition = "@tipoFuenteEvaluator.esDesastre(#fuenteId)"*/)
  public List<HechoOutputDTO> importarHechos(String fuenteId){
    System.out.println(">>> EJECUTANDO IMPORT REAL <<<");

    Fuente fuente = this.fuenteRepository.findById(fuenteId).orElse(null);

    return fuente.importarHechos();
  }
}
