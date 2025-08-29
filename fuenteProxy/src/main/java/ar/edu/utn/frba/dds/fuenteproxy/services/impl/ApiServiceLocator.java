package ar.edu.utn.frba.dds.fuenteproxy.services.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.apiService.DesastresNaturalesService;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.apiService.IapiAConsumirService;
import ar.edu.utn.frba.dds.fuenteproxy.services.impl.apiService.MetamapaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ApiServiceLocator {
  @Autowired
  private DesastresNaturalesService desastresService;
  @Autowired
  private MetamapaService metamapaService;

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

}
