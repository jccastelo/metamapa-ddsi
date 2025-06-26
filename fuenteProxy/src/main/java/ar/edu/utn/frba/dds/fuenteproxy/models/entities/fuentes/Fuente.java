package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.*;
import java.util.List;


public interface Fuente {
  public void setID (Long unID);
  public List<HechoOutputDTO> importarHechos();
  public Long getId();
  public EstrategiaImportacionProxy getEstrategia();
  public String getDireccionDeLaFuente();
}
