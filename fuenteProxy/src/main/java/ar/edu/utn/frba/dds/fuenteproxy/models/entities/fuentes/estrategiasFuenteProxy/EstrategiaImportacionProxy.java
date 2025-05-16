package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import java.util.List;

public interface EstrategiaImportacionProxy {

  List<Hecho> leerArchivo(String rutaFuente);
}
