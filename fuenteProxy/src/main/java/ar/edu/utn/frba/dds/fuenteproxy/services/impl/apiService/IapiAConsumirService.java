package ar.edu.utn.frba.dds.fuenteproxy.services.impl.apiService;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.IInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import java.util.List;
import org.springframework.web.reactive.function.client.WebClient;

public interface IapiAConsumirService {
  public List<HechoOutputDTO> getAllHechos(Fuente unaFuente);
  public List<HechoOutputDTO> getHechosPorPagina(Integer page, Integer per_page, Fuente unaFuente);
  public HechoOutputDTO getHechoById(Fuente unaFuente, Long id);
  public WebClient obtenerWebClient(Fuente fuenteDeOrigen);
  public HechoOutputDTO hechoOutputDTO(IInputDTO input);
}
