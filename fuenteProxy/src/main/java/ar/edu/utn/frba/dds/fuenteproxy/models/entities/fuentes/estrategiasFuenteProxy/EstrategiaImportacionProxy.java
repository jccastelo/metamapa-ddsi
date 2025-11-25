package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.IInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import java.util.List;

public interface EstrategiaImportacionProxy {
  List<HechoOutputDTO> obtenerHechosDeFuente(String url, Proxy proxy);

  HechoOutputDTO obtenerHechoParticular(String url, String idHecho);
  HechoOutputDTO convertirAHecho(IInputDTO input);
}
