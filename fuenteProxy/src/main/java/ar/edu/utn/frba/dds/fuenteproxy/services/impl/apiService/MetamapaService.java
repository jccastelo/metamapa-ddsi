package ar.edu.utn.frba.dds.fuenteproxy.services.impl.apiService;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.IInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.MetamapaResponseDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuentesRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechosRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class MetamapaService implements IapiAConsumirService {
  @Autowired
  private IFuentesRepository repositorioDeFuentes;
  @Autowired
  private IHechosRepository repositorioDeHechos;
  @Autowired
  private WebClient.Builder webClientBuilder;
  @Override
  public List<HechoOutputDTO> getAllHechos(Fuente unaFuente) {
    WebClient webClient = obtenerWebClient(unaFuente);
    return webClient
        .get()
        .uri(uriBuilder -> uriBuilder
            .path("/miServicio")
            .build())
        .retrieve()
        .bodyToMono(MetamapaResponseDTO.class)
        .map(response -> response.getHechos())
        .block();
  }
  @Override
  public List<HechoOutputDTO> getHechosPorPagina(Integer page, Integer per_page, Fuente unaFuente) {
    //Todo, como pagino?
    return getAllHechos(unaFuente);
  }
  @Override
  public HechoOutputDTO getHechoById(Fuente unaFuente, Long id) {
    //Todo, cuando expongamos el servicio lo hacemos
    return null;
  }
  public WebClient obtenerWebClient(Fuente unaFuente){
    return webClientBuilder.baseUrl(unaFuente.getEstrategia().getBaseUrl()).build();
  }

  @Override
  public HechoOutputDTO hechoOutputDTO(IInputDTO inputOriginal) {
    return (HechoOutputDTO) inputOriginal;
  }
}
