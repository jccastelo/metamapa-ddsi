package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.IInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.MetamapaResponseDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Coleccion;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;


public class EstrategiaMetamapa implements EstrategiaImportacionProxy {
  @Value("${metamapaMock}")
  private String rutaDeLaFuente;
  /*public EstrategiaMetamapa(String rutaDelServicio){
    this.rutaDeLaFuente = rutaDelServicio;
  }*/
  public EstrategiaMetamapa(String url) {
    this.rutaDeLaFuente = url;
  }
  @Override
  public List<HechoOutputDTO> obtenerHechosDeFuente() {
    if(rutaDeLaFuente==null){
      System.out.printf("Ruta del servicio: %s \n", rutaDeLaFuente);
      return new ArrayList<>();
    }
    else {
      WebClient webClient = WebClient.builder().baseUrl(rutaDeLaFuente).build();

      List<HechoOutputDTO> listaDeHechos = webClient
          .get()
          .uri(uriBuilder -> uriBuilder
              .path("/hechos")
              .build())
          .retrieve()
          .bodyToMono(MetamapaResponseDTO.class)
          .map(MetamapaResponseDTO::getHechos)
          .block();
      return listaDeHechos;
    }
  }
  public List<Coleccion> obtenerColecciones(){
    return null;
  }

  public List<Hecho> obtenerHechosDeColeccion(String identificadorColeccion) {
    return null;
  }

  public void enviarSolicitudDeEliminacion(){

  }
  @Override
  public HechoOutputDTO convertirAHecho(IInputDTO input) {
    return null;
  }
}
