package ar.edu.utn.frba.dds.servicioagregador.services.fuenteFactory;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Archivo;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteDinamica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteEstatica;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Proxy;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteDinamicaAdapter;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteEstaticaAdapter;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteProxyAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FuenteFactory {
  @Autowired
  private FuenteEstaticaAdapter fuenteEstaticaAdapter;
  @Autowired
  private FuenteDinamicaAdapter fuenteDinamicaAdapter;
  @Autowired
  private FuenteProxyAdapter fuenteProxyAdapter;

  public FuenteEstatica crearFuenteEstatica(Archivo archivo) {
    FuenteEstatica fuente = new FuenteEstatica(archivo, fuenteEstaticaAdapter);
    return fuente;
  }

  public FuenteEstatica crearFuenteEstatica() {
    FuenteEstatica fuente = new FuenteEstatica(fuenteEstaticaAdapter);
    return fuente;
  }

  public FuenteDinamica crearFuenteDinamica() {
    FuenteDinamica fuente = new FuenteDinamica(fuenteDinamicaAdapter);
    return fuente;
  }

  public FuenteProxy crearFuenteProxy() {
    FuenteProxy fuente = new FuenteProxy(fuenteProxyAdapter);
    return fuente;
  }

  public FuenteProxy crearFuenteProxy(Proxy proxy) {
    FuenteProxy fuente = new FuenteProxy(proxy, fuenteProxyAdapter);
    return fuente;
  }

  public void setearFuenteEstaticaAdapter(FuenteEstatica fuenteEstatica) {
    fuenteEstatica.setFuenteEstaticaAdapter(fuenteEstaticaAdapter);
  }

  public void setearFuenteDinamicaAdapter(FuenteDinamica fuenteDinamica) {
    fuenteDinamica.setAdapter(fuenteDinamicaAdapter);
  }

  public void setearFuenteProxyAdapter(FuenteProxy fuenteProxy) {
    fuenteProxy.setAdapter(fuenteProxyAdapter);
  }
}
