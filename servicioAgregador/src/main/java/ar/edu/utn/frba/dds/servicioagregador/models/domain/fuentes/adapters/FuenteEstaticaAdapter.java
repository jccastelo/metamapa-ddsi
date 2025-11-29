package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Archivo;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.mappers.HechoEstaticoMapper;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.ConversorCoordenadas;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.request.Coordenada;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.response.Ubicacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class FuenteEstaticaAdapter {
  private WebClient webClient;

  private String baseUrl;

  @Autowired
  private HechoEstaticoMapper mapper;

  @Autowired
  private ConversorCoordenadas conversorCoordenadas;

  public FuenteEstaticaAdapter(@Value("${url.fuente.estatica}") String baseUrl) {
    this.baseUrl = baseUrl;
    this.webClient = WebClient.create(this.baseUrl);
  }

  public List<Hecho> importarHechos(Archivo archivo, Fuente fuenteEstatica) {
    Flux<Hecho> hechoFlux;
    if (archivo != null) {
      hechoFlux = webClient
          .get()
          .uri("/{idArchivo}/hechos", archivo.getId())
          .retrieve()
          .bodyToFlux(HechoInputDTO.class)
          .map(this.mapper::mapearHecho);
    } else {
      hechoFlux = webClient
          .get()
          .uri("/hechos")
          .retrieve()
          .bodyToFlux(HechoInputDTO.class)
          .map(this.mapper::mapearHecho);
    }

    List<Hecho> hechosImportados = hechoFlux.collectList().block();

    // seteo fuentes
    if (hechosImportados != null) {
      hechosImportados.forEach(h -> h.setFuente(fuenteEstatica));
    }

    // seteo provincias
    try {
      hechosImportados = setearProvincias(hechosImportados);
    } catch (Exception e) {
      System.out.println("Error al setear provincias: " + e.getMessage());
    }
    return hechosImportados;

  }

  public List<Hecho> importarHechosRecientes(Fuente fuenteEstatica) {
    List<Hecho> hechosRecientesImportados;
    var unaHora = 1;
    LocalDateTime fechaAlta = LocalDateTime.now().minusHours(unaHora);
    String path = this.baseUrl + "/hechos";

    hechosRecientesImportados = webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path(path)
            .queryParam("fechaAlta", fechaAlta)
            .build())
        .retrieve()
        .bodyToFlux(HechoInputDTO.class)
        .map(this.mapper::mapearHecho)
        .collectList()
        .block();

    if (hechosRecientesImportados != null) {
      hechosRecientesImportados.forEach(hecho -> hecho.setFuente(fuenteEstatica));
    }
    return hechosRecientesImportados;
  }

  public void eliminarHecho(Hecho hecho) {
    Map<String, Object> body = new HashMap<>();
    body.put("estaEliminado", true);

    this.webClient.patch()
        .uri("/hechos/" + hecho.getId())
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue(body) // Como es un patch, veo mas optimo mandar el id y el estaEliminado en true de una
        .retrieve()
        .toBodilessEntity()
        .block();
  }


  public List<Hecho> setearProvincias(List<Hecho> hechos) {

    List<Hecho> hechosConCoords = hechos.stream()
        .filter(h -> h.getUbicacion() != null
            && h.getUbicacion().getProvincia() == null
            && h.getUbicacion().getCoordenadas() != null)
        .toList();

    if (!hechosConCoords.isEmpty()) {
      List<Coordenada> coords = hechosConCoords.stream()
          .map(h -> new Coordenada(
              h.getUbicacion().getCoordenadas().getLatitud(),
              h.getUbicacion().getCoordenadas().getLongitud()
          ))
          .toList();

      List<Ubicacion> ubicaciones = conversorCoordenadas
          .coordsToUbicaciones(coords)
          .defaultIfEmpty(Collections.emptyList())
          .block();

      if (ubicaciones != null) {
        for (int i = 0; i < hechosConCoords.size() && i < ubicaciones.size(); i++) {
          Ubicacion ubicacionGeoref = ubicaciones.get(i);
          if (ubicacionGeoref == null) {
            continue;
          }

          if (ubicacionGeoref.getProvincia() != null
              && ubicacionGeoref.getProvincia().getNombre() != null
              && !ubicacionGeoref.getProvincia().getNombre().isEmpty()) {
            hechosConCoords.get(i).getUbicacion().setProvincia(ubicacionGeoref.getProvincia().getNombre());
          }

          if (ubicacionGeoref.getMunicipio() != null
              && ubicacionGeoref.getMunicipio().getNombre() != null
              && !ubicacionGeoref.getMunicipio().getNombre().isEmpty()) {
            hechosConCoords.get(i).getUbicacion().setLocalidad(ubicacionGeoref.getMunicipio().getNombre());
          }
        }
      }
    }

    return hechos;
  }

}
