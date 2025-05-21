package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuentesRepository;
import ar.edu.utn.frba.dds.fuenteproxy.services.IFuenteService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class FuenteService implements IFuenteService {
  @Autowired
  private IFuentesRepository repositorioDeFuentes;
  @Autowired
  private WebClient.Builder webClientBuilder;
  @Autowired
  private DesastresNaturalesService desastresService;
  @Autowired
  private MetamapaService metamapaService;
  public Fuente buscarPorID(Long id){
    return repositorioDeFuentes.findById(id);
  }
  public List<HechoOutputDTO> obtenerHechosDeOrigen(Integer page, Integer per_page, Long id){
    EstrategiaImportacionProxy estrategiaUsada = repositorioDeFuentes.findById(id).getEstrategia();

    String urlServicio = estrategiaUsada.getBaseUrl();
    WebClient webClient = webClientBuilder.baseUrl(urlServicio).build();

    List<HechoOutputDTO> hechos ;

    switch(estrategiaUsada.getNombre()){
      case "desastres_naturales":
        //todo cambiar el getHechos por pagina por un get all hechos
        hechos = desastresService.getHechosPorPagina(page, per_page);
        break;
      case "metamapa" :
        hechos = metamapaService.getAllHechos();
        break;
      default:
        hechos = null;
        break;
    }
    return hechos;
  }
}
