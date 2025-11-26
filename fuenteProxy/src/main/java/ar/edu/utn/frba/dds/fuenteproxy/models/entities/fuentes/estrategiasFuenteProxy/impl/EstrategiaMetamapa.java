package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.IInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.ProxyDto;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.MetamapaResponseDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Coleccion;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.reactive.function.client.WebClient;

public class EstrategiaMetamapa implements EstrategiaImportacionProxy {
  private WebClient webClient;
  public EstrategiaMetamapa(WebClient webClient) {
    this.webClient = webClient;
  }

  @Override
  public List<HechoOutputDTO> obtenerHechosDeFuente(String rutaDeLaFuente, Proxy proxy) {
    if(rutaDeLaFuente == null){
      System.out.printf("Ruta del servicio: %s \n", rutaDeLaFuente);
      return new ArrayList<>();
    }
    else {
      this.webClient = WebClient.builder().baseUrl(rutaDeLaFuente).build();

      List<HechoOutputDTO> listaDeHechos = webClient
          .get()
          .uri(uriBuilder -> uriBuilder
              .path("/hechos")
              .build())
          .retrieve()
          .bodyToMono(MetamapaResponseDTO.class)
          .map(MetamapaResponseDTO::getHechos)
          .block();

      if (listaDeHechos != null) {
        listaDeHechos.forEach(h -> h.setProxy(new ProxyDto(proxy.getId(), proxy.getNombre())));
      }

      return listaDeHechos;
    }
  }

  @Override
  public HechoOutputDTO obtenerHechoParticular(String url, String idHecho) {
    this.webClient = WebClient.builder().baseUrl(url).build();
    var ruta = "/hechos/" + idHecho;

    return webClient
        .get()
        .uri(uriBuilder -> uriBuilder
            .path(ruta)
            .build())
        .retrieve()
        .bodyToMono(HechoOutputDTO.class)
        .block();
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
