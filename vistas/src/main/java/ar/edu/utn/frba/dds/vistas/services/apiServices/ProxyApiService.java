package ar.edu.utn.frba.dds.vistas.services.apiServices;

import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import ar.edu.utn.frba.dds.vistas.dtos.ProxyDto;
import ar.edu.utn.frba.dds.vistas.exceptions.NotFoundException;
import ar.edu.utn.frba.dds.vistas.services.internal.WebApiCallerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;

@Service
public class ProxyApiService {

  private String urlproxy;
  private final WebApiCallerService webApiCallerService;

  public ProxyApiService(@Value("${url.fuente.proxy}") String urlproxy,
                            WebApiCallerService webApiCallerService) {
    this.urlproxy = urlproxy;
    this.webApiCallerService = webApiCallerService;
  }

  public List<ProxyDto> obtenerProxies() {
    return this.webApiCallerService.getList(this.urlproxy + "/proxys", ProxyDto.class);
  }

  public HechoDto obtenerHecho(String id) {
    return this.webApiCallerService.getWithoutAuth(this.urlproxy + "/hechos/" + id, HechoDto.class);
  }

}
