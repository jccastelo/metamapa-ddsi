package ar.edu.utn.frba.dds.servicioagregador.converters;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso.AlgoAbsoluta;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso.AlgoMayoriaSimple;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso.AlgoMultiplesMenciones;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.consenso.IAlgoritmoDeConsenso;
import jakarta.persistence.AttributeConverter;

public class AlgoritmoDeConsensoConverter implements AttributeConverter<IAlgoritmoDeConsenso, String> {
  @Override
  public String convertToDatabaseColumn(IAlgoritmoDeConsenso algoritmoDeConsenso) {

    if (algoritmoDeConsenso == null) {
      return null;
    }

    String algoritmo = "";

    if (algoritmoDeConsenso instanceof AlgoAbsoluta) {
      algoritmo = "absoluta";
    } else if (algoritmoDeConsenso instanceof AlgoMayoriaSimple) {
      algoritmo = "mayoria_simple";
    } else if (algoritmoDeConsenso instanceof AlgoMultiplesMenciones) {
      algoritmo = "multiples_menciones";
    }

    return algoritmo;

  }

  @Override
  public IAlgoritmoDeConsenso convertToEntityAttribute(String s) {

    if (s == null) {
      return null;
    }

    IAlgoritmoDeConsenso algoritmoDeConsenso;

    switch (s) {
      case "absoluta" -> algoritmoDeConsenso = new AlgoAbsoluta();
      case "mayoria_simple" -> algoritmoDeConsenso = new AlgoMayoriaSimple();
      case "multiples_menciones" -> algoritmoDeConsenso = new AlgoMultiplesMenciones();
      default -> algoritmoDeConsenso = null;
    };


    return algoritmoDeConsenso;
  }
}
