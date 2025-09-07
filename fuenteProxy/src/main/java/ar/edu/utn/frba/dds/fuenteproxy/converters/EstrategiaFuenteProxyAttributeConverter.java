package ar.edu.utn.frba.dds.fuenteproxy.converters;

import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaDesastresNaturales;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaMetamapa;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.springframework.web.reactive.function.client.WebClient;

@Converter(autoApply = true)
public class EstrategiaFuenteProxyAttributeConverter implements AttributeConverter<EstrategiaImportacionProxy, String>{
  @Override
  public String convertToDatabaseColumn(EstrategiaImportacionProxy estrategiaImportacionProxy) {
    if(estrategiaImportacionProxy == null) {
      return null;
    }

    String estrategia = "";

    if(estrategiaImportacionProxy instanceof EstrategiaMetamapa) {
      estrategia = "METAMAPA";
    }
    else if (estrategiaImportacionProxy instanceof EstrategiaDesastresNaturales) {
      estrategia = "APIDESASTRES";
    }

    return estrategia;
  }

  @Override
  public EstrategiaImportacionProxy convertToEntityAttribute(String estrategia) {
    WebClient webClient = WebClient.builder().build();
    if(estrategia == null) {
      return null;
    }

    EstrategiaImportacionProxy estrategiaImportacionProxy;

    switch (estrategia) {
      case "METAMAPA": estrategiaImportacionProxy = new EstrategiaMetamapa(webClient); break;
      case "APIDESASTRES": estrategiaImportacionProxy = new EstrategiaDesastresNaturales(webClient); break;
      default: estrategiaImportacionProxy = null;
    }

    return estrategiaImportacionProxy;
  }
}
