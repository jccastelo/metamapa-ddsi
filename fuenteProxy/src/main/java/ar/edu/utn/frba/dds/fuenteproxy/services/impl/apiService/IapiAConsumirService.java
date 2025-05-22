package ar.edu.utn.frba.dds.fuenteproxy.services.impl.apiService;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import java.util.List;

public interface IapiAConsumirService {
  public List<HechoOutputDTO> getAllHechos();
  public List<HechoOutputDTO> getHechosPorPagina(Integer page, Integer per_page);
  public HechoOutputDTO getHechoById(Long id);
}
