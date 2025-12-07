package ar.edu.utn.frba.dds.vistas.services.internal;

import ar.edu.utn.frba.dds.vistas.dtos.auth.AuthResponseDTO;
import ar.edu.utn.frba.dds.vistas.dtos.auth.RefreshTokenDTO;
import ar.edu.utn.frba.dds.vistas.exceptions.NotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
public class WebApiCallerService {

  private final WebClient webClient;
  private final String authServiceUrl;

  public WebApiCallerService(@Value("${auth.service.url}") String authServiceUrl) {
    this.webClient = WebClient.builder().build();
    this.authServiceUrl = authServiceUrl;
  }

  /**
   * Ejecuta una llamada al API con manejo automático de refresh token
   * @param apiCall función que ejecuta la llamada al API
   * @return resultado de la llamada al API
   */
  public <T> T executeWithTokenRetry(ApiCall<T> apiCall) {
    String accessToken = getAccessTokenFromSession();
    String refreshToken = getRefreshTokenFromSession();

    if (accessToken == null) {
      throw new RuntimeException("No hay token de acceso disponible");
    }

    try {
      // Primer intento con el token actual
      return apiCall.execute(accessToken);
    } catch (WebClientResponseException e) {
      if ((e.getStatusCode() == HttpStatus.UNAUTHORIZED || e.getStatusCode() == HttpStatus.FORBIDDEN) && refreshToken != null) {
        try {
          // Token expirado, intentar refresh
          AuthResponseDTO newTokens = refreshToken(refreshToken);

          // Segundo intento con el nuevo token
          return apiCall.execute(newTokens.getAccessToken());
        } catch (Exception refreshError) {
          throw new RuntimeException("Error al refrescar token y reintentar: " + refreshError.getMessage(), refreshError);
        }
      }
      if(e.getStatusCode() == HttpStatus.NOT_FOUND) {
        throw new NotFoundException(e.getMessage());
      }
      throw new RuntimeException("Error en llamada al API: " + e.getMessage(), e);
    } catch (Exception e) {
      throw new RuntimeException("Error de conexión con el servicio: " + e.getMessage(), e);
    }
  }

  /**
   * Ejecuta una llamada HTTP GET
   */
  public <T> T get(String url, Class<T> responseType) {
    return executeWithTokenRetry(accessToken ->
        webClient
            .get()
            .uri(url)
            .header("Authorization", "Bearer " + accessToken)
            .retrieve()
            .bodyToMono(responseType)
            .block()
    );
  }

  public <T> T getWithoutAuth(String url, Class<T> responseType) {
    return webClient
            .get()
            .uri(url)
            .retrieve()
            .bodyToMono(responseType)
            .block();
  }

  /**
   * Ejecuta una llamada HTTP GET que retorna una lista
   */
  public <T> java.util.List<T> getList(String url, Class<T> responseType) {
    return executeWithTokenRetry(accessToken ->
        webClient
            .get()
            .uri(url)
            .header("Authorization", "Bearer " + accessToken)
            .retrieve()
            .bodyToFlux(responseType)
            .collectList()
            .block()
    );
  }

  public <T> java.util.List<T> getListWithoutAuth(String url, Class<T> responseType) {
    return webClient
            .get()
            .uri(url)
            .retrieve()
            .bodyToFlux(responseType)
            .collectList()
            .block();
  }

  /**
   * Ejecuta una llamada HTTP GET con un token específico (sin usar sesión)
   */
  public <T> T getWithAuth(String url, String accessToken, Class<T> responseType) {
    try {
      return webClient
          .get()
          .uri(url)
          .header("Authorization", "Bearer " + accessToken)
          .retrieve()
          .bodyToMono(responseType)
          .block();
    } catch (Exception e) {
      throw new RuntimeException("Error en llamada al API: " + e.getMessage(), e);
    }
  }

  /**
   * Ejecuta una llamada HTTP POST
   */
  public <T> T post(String url, Object body, Class<T> responseType) {
    return executeWithTokenRetry(accessToken ->
        webClient
            .post()
            .uri(url)
            .header("Authorization", "Bearer " + accessToken)
            .bodyValue(body)
            .retrieve()
            .bodyToMono(responseType)
            .block()
    );
  }

  /**
   * Ejecuta una llamada HTTP POST con un token explícito (sin leer sesión).
   * Útil para hilos @Async donde no hay HttpServletRequest disponible.
   */
  public <T> T postWithAuth(String url, Object body, String accessToken, Class<T> responseType) {
    try {
      return webClient
          .post()
          .uri(url)
          .header("Authorization", "Bearer " + accessToken)
          .bodyValue(body)
          .retrieve()
          .bodyToMono(responseType)
          .block();
    } catch (Exception e) {
      throw new RuntimeException("Error en llamada al API: " + e.getMessage(), e);
    }
  }

  /**
   * Refresca tokens para escenarios sin sesión (async). No escribe en HttpSession.
   */
  public AuthResponseDTO refreshTokensForAsync(String refreshToken) {
    try {
      RefreshTokenDTO refreshRequest = RefreshTokenDTO.builder()
          .refreshToken(refreshToken)
          .build();

      return webClient
          .post()
          .uri(authServiceUrl + "/auth/refresh")
          .bodyValue(refreshRequest)
          .retrieve()
          .bodyToMono(AuthResponseDTO.class)
          .block();
    } catch (Exception e) {
      throw new RuntimeException("Error al refrescar token (async): " + e.getMessage(), e);
    }
  }

  public <T> T postMultipart(String url, MultipartFile archivo, Class<T> responseType) {
    MultipartBodyBuilder builder = new MultipartBodyBuilder();
    builder.part("archivo", archivo.getResource());

    return executeWithTokenRetry(accessToken ->
        webClient.post()
            .uri(url)
            .header("Authorization", "Bearer " + accessToken)
            .contentType(MediaType.MULTIPART_FORM_DATA)
            .body(BodyInserters.fromMultipartData(builder.build()))
            .retrieve()
            .bodyToMono(responseType)
            .block()
    );
  }

  /**
   * Envía multipart/form-data construyendo la parte a partir de un array de bytes (útil para tareas asíncronas
   * donde el MultipartFile temporal ya no existe en el hilo trabajador).
   */
  public <T> T postMultipartFromBytes(String url, byte[] bytes, String filename, Class<T> responseType) {
    MultipartBodyBuilder builder = new MultipartBodyBuilder();
    ByteArrayResource resource = new ByteArrayResource(bytes) {
      @Override
      public String getFilename() {
        return filename;
      }
    };

    builder.part("archivo", resource);

    return executeWithTokenRetry(accessToken ->
        webClient.post()
            .uri(url)
            .header("Authorization", "Bearer " + accessToken)
            .contentType(MediaType.MULTIPART_FORM_DATA)
            .body(BodyInserters.fromMultipartData(builder.build()))
            .retrieve()
            .bodyToMono(responseType)
            .block()
    );
  }

  /**
   * Ejecuta una llamada HTTP PUT
   */
  public <T> T put(String url, Object body, Class<T> responseType) {
    return executeWithTokenRetry(accessToken ->
        webClient
            .put()
            .uri(url)
            .header("Authorization", "Bearer " + accessToken)
            .bodyValue(body)
            .retrieve()
            .bodyToMono(responseType)
            .block()
    );
  }

  /**
   * Ejecuta una llamada HTTP DELETE
   */
  public void delete(String url) {
    executeWithTokenRetry(accessToken -> {
      webClient
          .delete()
          .uri(url)
          .header("Authorization", "Bearer " + accessToken)
          .retrieve()
          .bodyToMono(Void.class)
          .block();
      return null;
    });
  }

  /**
   * Refresca el access token usando el refresh token
   */
  private AuthResponseDTO refreshToken(String refreshToken) {
    try {
      RefreshTokenDTO refreshRequest = RefreshTokenDTO.builder()
          .refreshToken(refreshToken)
          .build();

      AuthResponseDTO response = webClient
          .post()
          .uri(authServiceUrl + "/auth/refresh")
          .bodyValue(refreshRequest)
          .retrieve()
          .bodyToMono(AuthResponseDTO.class)
          .block();

      // Actualizar tokens en sesión
      updateTokensInSession(response.getAccessToken(), response.getRefreshToken());
      return response;
    } catch (Exception e) {
      throw new RuntimeException("Error al refrescar token: " + e.getMessage(), e);
    }
  }

  /**
   * Obtiene el access token de la sesión
   */
  private String getAccessTokenFromSession() {
    ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
    HttpServletRequest request = attributes.getRequest();
    return (String) request.getSession().getAttribute("accessToken");
  }

  /**
   * Obtiene el refresh token de la sesión
   */
  private String getRefreshTokenFromSession() {
    ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
    HttpServletRequest request = attributes.getRequest();
    return (String) request.getSession().getAttribute("refreshToken");
  }

  /**
   * Actualiza los tokens en la sesión
   */
  private void updateTokensInSession(String accessToken, String refreshToken) {
    ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
    HttpServletRequest request = attributes.getRequest();

    request.getSession().setAttribute("accessToken", accessToken);
    request.getSession().setAttribute("refreshToken", refreshToken);
  }

  /**
   * Interfaz funcional para ejecutar llamadas al API con token
   */
  @FunctionalInterface
  public interface ApiCall<T> {
    T execute(String accessToken) throws Exception;
  }
}