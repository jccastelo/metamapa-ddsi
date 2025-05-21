package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.services.IapiAConsumirService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MetamapaService implements IapiAConsumirService {
  //Todo falta implementar comunicacion con otro servicio metamapa
  @Override
  public List<HechoOutputDTO> getAllHechos() {
    return null;
  }
  @Override
  public List<HechoOutputDTO> getHechosPorPagina(Integer page, Integer per_page) {
    return null;
  }
  @Override
  public HechoOutputDTO getHechoById(Long id) {
    return null;
  }
}
