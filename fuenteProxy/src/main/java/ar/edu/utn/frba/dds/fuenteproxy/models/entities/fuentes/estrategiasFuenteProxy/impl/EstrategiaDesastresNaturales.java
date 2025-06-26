package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.IInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesInputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.input.DesastresNaturalesResponseDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Archivo;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Categoria;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Contribuyente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Etiqueta;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.contenidoMultimedia.ContenidoMultimedia;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.headers.Authorization;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.origen.Origen;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.ubicacion.Ubicacion;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
@Getter
@Setter
public class EstrategiaDesastresNaturales implements EstrategiaImportacionProxy {
  private Authorization accessToken;
  @Override
  public HechoOutputDTO convertirAHecho(IInputDTO input) {
    DesastresNaturalesInputDTO inputOriginal = (DesastresNaturalesInputDTO) input;
    HechoOutputDTO hechoDTO = new HechoOutputDTO();
    hechoDTO.setId(inputOriginal.getId());
    hechoDTO.setTitulo(inputOriginal.getTitulo());
    hechoDTO.setDescripcion(inputOriginal.getDescripcion());
    hechoDTO.setCategoria(inputOriginal.getCategoria());
    hechoDTO.setLatitud(inputOriginal.getLatitud());
    hechoDTO.setLongitud(inputOriginal.getLongitud());
    hechoDTO.setFechaAcontecimiento(inputOriginal.getFecha_hecho());
    hechoDTO.setFechaDeCarga(inputOriginal.getCreated_at());
    return hechoDTO;
  }
  @Override
  public List<HechoOutputDTO> obtenerHechosDeFuente(String urlServicio) {
    WebClient webClient = WebClient.builder().baseUrl(urlServicio).build();

    AtomicInteger page = new AtomicInteger(1);
    Integer perPage = 100;

    List<HechoOutputDTO> listaCompleta = new ArrayList<>();
    List<HechoOutputDTO> listaDePagina;

    do {
      Integer paginaActual = page.get();
      listaDePagina = webClient
          .get()
          .uri(uriBuilder -> uriBuilder
              .path("/api/desastres")
              .queryParam("page", paginaActual)
              .queryParam("per_page", perPage)
              .build())
          .header(HttpHeaders.AUTHORIZATION, this.accessToken.obtenerAutorizacion())
          .retrieve()
          .bodyToMono(DesastresNaturalesResponseDTO.class)
          .map(response -> response.getData().stream()
              .map(this::convertirAHecho)
              .toList())
          .block();

      if (listaDePagina != null) {
        listaCompleta.addAll(listaDePagina);
        page.incrementAndGet();
      }
    } while (listaDePagina != null && !listaDePagina.isEmpty());
    return listaCompleta;
  }
}
