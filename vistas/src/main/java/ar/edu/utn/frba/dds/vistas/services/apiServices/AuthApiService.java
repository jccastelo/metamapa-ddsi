package ar.edu.utn.frba.dds.vistas.services.apiServices;

import ar.edu.utn.frba.dds.vistas.dtos.auth.RegisterRequest;
import ar.edu.utn.frba.dds.vistas.services.internal.WebApiCallerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class AuthApiService {

  private final WebClient webClient;
  private String urlAuth;
  private final WebApiCallerService webApiCallerService;

  public AuthApiService(@Value("${auth.service.url}") String urlAuth,
                             WebApiCallerService webApiCallerService) {
    this.urlAuth = urlAuth;
    this.webClient = WebClient.builder().build();
    this.webApiCallerService = webApiCallerService;
  }

  public RegisterRequest conseguirNombreApellido(String username) {
    return this.webApiCallerService.get(this.urlAuth + "/auth/user/nombre-apellido/" + username, RegisterRequest.class);
  }

}
