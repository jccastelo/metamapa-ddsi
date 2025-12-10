package ar.edu.utn.frba.dds.servicioagregador.services;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.auth.Permiso;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.auth.Rol;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.auth.UserRolesPermissionsDTO;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;

/**
 * Servicio que consulta al Servicio de Autenticación para validar tokens.
 */
@Service
public class AuthService {

  private final RestTemplate restTemplate;
  private final String authServiceUrl;

  public AuthService(RestTemplateBuilder restTemplateBuilder,
                     @Value("${auth.service.url}") String authServiceUrl) {
    this.restTemplate = restTemplateBuilder.build();
    this.authServiceUrl = authServiceUrl;
  }

  /**
   * Consulta al servicio de auth para obtener roles y permisos del usuario autenticado.
   * @param accessToken Token JWT del usuario.
   * @return Datos del usuario con sus roles y permisos.
   */
  public UserRolesPermissionsDTO obtenerRolesPermisos(String accessToken) {
    HttpHeaders headers = new HttpHeaders();
    headers.set("Authorization", "Bearer " + accessToken);

    HttpEntity<Void> request = new HttpEntity<>(headers);

    try {

      ResponseEntity<UserRolesPermissionsDTO> response = restTemplate.exchange(
          authServiceUrl + "/auth/user/roles-permisos",
          HttpMethod.GET,
          request,
          UserRolesPermissionsDTO.class
      );

      return response.getBody();
    } catch (Exception e) {
      throw new SecurityException("No se pudo validar el token: " + e.getMessage());
    }
  }

  /**
   * Verifica si el usuario tiene un permiso específico.
   * @param token Token JWT del usuario.
   * @param permisoRequerido Permiso a verificar.
   * @return true si tiene el permiso, false en caso contrario.
   */
  public boolean tienePermiso(String token, Permiso permisoRequerido) {
    try {
      UserRolesPermissionsDTO data = obtenerRolesPermisos(token);
      return data.getPermisos().contains(permisoRequerido);
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Verifica si el usuario tiene un rol específico.
   * @param token Token JWT del usuario.
   * @param rolRequerido Rol a verificar.
   * @return true si tiene el rol, false en caso contrario.
   */
  public boolean tieneRol(String token, Rol rolRequerido) {
    try {
      UserRolesPermissionsDTO data = obtenerRolesPermisos(token);
      return data.getRol().equals(rolRequerido);
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Obtiene el username del token validado.
   * @param token Token JWT del usuario.
   * @return Username del usuario.
   */
  public String obtenerUsername(String token) {
    try {
      UserRolesPermissionsDTO data = obtenerRolesPermisos(token);
      return data.getUsername();
    } catch (Exception e) {
      throw new SecurityException("No se pudo obtener el usuario del token");
    }
  }
}

