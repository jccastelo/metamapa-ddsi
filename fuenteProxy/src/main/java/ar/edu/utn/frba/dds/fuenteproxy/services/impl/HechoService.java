package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IFuentesRepository;
import ar.edu.utn.frba.dds.fuenteproxy.models.repositories.IHechosRepository;
import ar.edu.utn.frba.dds.fuenteproxy.services.IHechoService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HechoService implements IHechoService {
  @Autowired
  IHechosRepository repositorioDeHechos;
  @Autowired
  IFuentesRepository repositorioDeFuentes;

  public List<HechoOutputDTO> obtenerTodosLosHechos(){
    return null;
  }
}
