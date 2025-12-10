package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.dtos.auth.AuthResponseDTO;
import ar.edu.utn.frba.dds.vistas.dtos.auth.RegisterRequest;
import ar.edu.utn.frba.dds.vistas.dtos.auth.UserRolesPermissionsDTO;
import ar.edu.utn.frba.dds.vistas.services.internal.WebApiCallerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.Map;

@Service
public class LoginService {

  private final WebClient webClient;
  private final String authServiceUrl;
  private final WebApiCallerService webApiCallerService;

  public LoginService(@Value("${auth.service.url}") String authServiceUrl,
                      WebApiCallerService webApiCallerService) {
    this.webClient = WebClient.builder().build();
    this.authServiceUrl = authServiceUrl;
    this.webApiCallerService = webApiCallerService;
  }

  public AuthResponseDTO login(String username, String password) {
    try {
      AuthResponseDTO response = webClient
          .post()
          .uri(authServiceUrl + "/auth/login")
          .bodyValue(Map.of(
              "username", username,
              "password", password
          ))
          .retrieve()
          .bodyToMono(AuthResponseDTO.class)
          .block();
      return response;
    } catch (WebClientResponseException e) {
      if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
        return null;
      }
      throw new RuntimeException("Error en el servicio de autenticación: " + e.getMessage(), e);
    } catch (Exception e) {
      throw new RuntimeException("Error de conexión con el servicio de autenticación: " + e.getMessage(), e);
    }
  }

  public void crearUsuario(RegisterRequest request) {
    webClient.post()
        .uri(authServiceUrl + "/auth/register")
        .bodyValue(request)
        .retrieve()
        .toBodilessEntity()
        .block();
  }

  public UserRolesPermissionsDTO getRolesPermisos(String accessToken) {
    try {
      UserRolesPermissionsDTO response = this.webApiCallerService.getWithAuth(
          authServiceUrl + "/auth/user/roles-permisos",
          accessToken,
          UserRolesPermissionsDTO.class
      );
      return response;
    } catch (Exception e) {
      throw new RuntimeException("Error al obtener roles y permisos: " + e.getMessage(), e);
    }
  }

}
