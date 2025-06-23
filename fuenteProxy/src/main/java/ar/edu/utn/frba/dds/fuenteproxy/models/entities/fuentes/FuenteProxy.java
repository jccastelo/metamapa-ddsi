package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import java.util.List;

public class FuenteProxy implements Fuente{
  private Long id;
  private String direccionDelaFuente;
  private EstrategiaImportacionProxy servicioDeImportacion;
  public FuenteProxy(EstrategiaImportacionProxy unaEstrategia, String url){
    this.servicioDeImportacion = unaEstrategia;
    this.direccionDelaFuente = url;
  }
  @Override
  public void setID(Long unID) {
    id = unID;
  }
  @Override
  public List<HechoOutputDTO> importarHechos() {
    return servicioDeImportacion.obtenerHechosDeFuente(this.direccionDelaFuente);
  }
  @Override
  public Long getId() {
    return this.id;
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
