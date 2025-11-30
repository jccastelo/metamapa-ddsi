package ar.edu.utn.frba.dds.servicioagregador.services.georef;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.request.Coordenada;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.request.CoordenadasRequest;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.response.Municipio;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.response.Provincia;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.response.Resultado;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.response.Ubicacion;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.response.UbicacionResponse;
import ar.edu.utn.frba.dds.servicioagregador.services.georef.response.UbicacionesResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class ConversorCoordenadas {

  private WebClient webClient;
  private String baseUrl;

  public ConversorCoordenadas(@Value("${url.georef}") String baseUrl) {
    this.baseUrl = baseUrl;
    this.webClient = WebClient.create(this.baseUrl);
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

      List<Ubicacion> ubicaciones = this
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

  public Mono<String> cordToProvincia(Double lat, Double lon) {
    return this.webClient
        .get()
        .uri(uriBuilder -> uriBuilder
          .path("/ubicacion")
          .queryParam("lat", lat)
          .queryParam("lon", lon)
          .build()
        )
        .retrieve()
        .bodyToMono(UbicacionResponse.class)
        .flatMap(resp -> {
          if (resp == null || resp.getUbicacion() == null || resp.getUbicacion().getProvincia() == null) {
            return Mono.empty();
          }
          return Mono.justOrEmpty(resp.getUbicacion().getProvincia().getNombre());
        });
  }

  public Mono<List<Ubicacion>> coordsToUbicaciones(List<Coordenada> coords) {

    List<List<Coordenada>> tandas = new ArrayList<>();
    for (int i = 0; i < coords.size(); i += 500) {
      tandas.add(coords.subList(i, Math.min(i + 500, coords.size())));
    }

    return Flux.fromIterable(tandas)
        .concatMap(tanda -> {
          CoordenadasRequest request = new CoordenadasRequest(tanda);
          return webClient.post()
              .uri("/ubicacion")
              .bodyValue(request)
              .retrieve()
              .bodyToMono(UbicacionesResponse.class)
              .map(resp -> {
                // Respuesta nula o sin resultados: lista de Ubicacion vacías del tamaño de la tanda
                if (resp == null || resp.getResultados() == null) {
                  List<Ubicacion> vacias = new ArrayList<>();
                  for (int i = 0; i < tanda.size(); i++) {
                    vacias.add(crearUbicacionVacia());
                  }
                  return vacias;
                }

                List<Resultado> resultados = resp.getResultados();

                List<Ubicacion> ubicacionesDeTanda = new ArrayList<>();
                for (Resultado res : resultados) {
                  if (res == null || res.getUbicacion() == null) {
                    ubicacionesDeTanda.add(this.crearUbicacionVacia());
                  } else {
                    ubicacionesDeTanda.add(res.getUbicacion());
                  }
                }

                // Normalizo tamaño: siempre tantas ubicaciones como coords en la tanda
                if (ubicacionesDeTanda.size() < tanda.size()) {
                  while (ubicacionesDeTanda.size() < tanda.size()) {
                    ubicacionesDeTanda.add(this.crearUbicacionVacia());
                  }
                } else if (ubicacionesDeTanda.size() > tanda.size()) {
                  return new ArrayList<>(ubicacionesDeTanda.subList(0, tanda.size()));
                }

                return ubicacionesDeTanda;
              });
        })
        .flatMapIterable(list -> list)
        .collectList();
  }

  private Ubicacion crearUbicacionVacia() {
    Ubicacion u = new Ubicacion();
    Provincia p = new Provincia();
    p.setNombre("");
    Municipio m = new Municipio();
    m.setNombre("");
    u.setProvincia(p);
    u.setMunicipio(m);
    return u;
  }
}
