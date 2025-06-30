package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class FuenteProxy implements Fuente{
  private Proxy proxy;
  private String direccionDelaFuente;
  private EstrategiaImportacionProxy servicioDeImportacion;

  public FuenteProxy(Proxy proxy, EstrategiaImportacionProxy unaEstrategia, String url){
    this.proxy = proxy;
    this.servicioDeImportacion = unaEstrategia;
    this.direccionDelaFuente = url;
  }

  @Override
  public List<HechoOutputDTO> importarHechos() {
    return servicioDeImportacion.obtenerHechosDeFuente(this.direccionDelaFuente, this.proxy);
  }

  @Override
  public EstrategiaImportacionProxy getEstrategia() {
    return this.servicioDeImportacion;
  }

  @Override
  public String getDireccionDeLaFuente() {
    return this.direccionDelaFuente;
  }
}
