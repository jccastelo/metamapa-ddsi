package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuentesRepository;
import ar.edu.utn.frba.dds.fuenteproxy.services.IFuenteService;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.apiService.DesastresNaturalesService;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.apiService.IapiAConsumirService;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.apiService.MetamapaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FuenteService implements IFuenteService {
  @Autowired
  private IFuentesRepository repositorioDeFuentes;
  @Autowired
  private DesastresNaturalesService desastresService;
  @Autowired
  private MetamapaService metamapaService;

  public Fuente buscarPorID(Long id){
    return repositorioDeFuentes.findById(id);
  }
  public IapiAConsumirService obtenerServicioDeFuente(Fuente unaFuente){
    switch(unaFuente.getEstrategia().getNombre()){
      case "desastres_naturales":
        return desastresService;
      case "metamapa" :
        return metamapaService;
      default:
        return null;
    }
  }
  public List<HechoOutputDTO> obtenerHechosDeOrigen(Integer page, Integer per_page, Long id){
    Fuente fuenteEncontrada = repositorioDeFuentes.findById(id);
    List<HechoOutputDTO> hechos = obtenerServicioDeFuente(fuenteEncontrada).getHechosPorPagina(page, per_page,fuenteEncontrada);
    return hechos;
  }
}
