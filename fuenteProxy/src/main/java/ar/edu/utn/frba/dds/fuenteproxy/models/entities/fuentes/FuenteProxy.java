package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import java.util.List;

public class FuenteProxy implements Fuente{
  private Long id;
  private EstrategiaImportacionProxy servicioDeImportacion;
  public FuenteProxy(EstrategiaImportacionProxy unaEstrategia){
    this.servicioDeImportacion = unaEstrategia;
  }
  @Override
  public void setID(Long unID) {
    id = unID;
  }
  @Override
  public List<Hecho> importarHechos() {
    //Todo revisar que los chicos usan este metodo pero q no deberia ser usado en fuentes proxy
    return null;
  }
  @Override
  public Long getId() {
    return this.id;
  }
  @Override
  public EstrategiaImportacionProxy getEstrategia() {
    return this.servicioDeImportacion;
  }
}
