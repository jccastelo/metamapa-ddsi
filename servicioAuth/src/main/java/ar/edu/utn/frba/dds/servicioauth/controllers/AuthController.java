package ar.edu.utn.frba.dds.servicioauth.controllers;

import ar.edu.utn.frba.dds.servicioauth.exceptions.NotFoundException;
import ar.edu.utn.frba.dds.servicioauth.models.dtos.AuthResponseDTO;
import ar.edu.utn.frba.dds.servicioauth.models.dtos.RefreshRequest;
import ar.edu.utn.frba.dds.servicioauth.models.dtos.RegisterDto;
import ar.edu.utn.frba.dds.servicioauth.models.dtos.TokenResponse;
import ar.edu.utn.frba.dds.servicioauth.models.dtos.UserRolesPermissionsDTO;
import ar.edu.utn.frba.dds.servicioauth.services.LoginService;
import ar.edu.utn.frba.dds.servicioauth.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:8086")
public class AuthController {

  @Autowired
  private LoginService loginService;

  @PostMapping("/login")
  public ResponseEntity<AuthResponseDTO> loginApi(@RequestBody Map<String, String> credentials) {
    try {
      String username = credentials.get("username");
      String password = credentials.get("password");

      // Validación básica de credenciales
      if (username == null || username.trim().isEmpty()
          || password == null || password.trim().isEmpty()) {
        return ResponseEntity.badRequest().build();
      }

      // Autenticar usuario usando el LoginService
      loginService.autenticarUsuario(username, password);

      // Generar tokens
      String accessToken = loginService.generarAccessToken(username);
      String refreshToken = loginService.generarRefreshToken(username);

      AuthResponseDTO response = AuthResponseDTO.builder()
          .accessToken(accessToken)
          .refreshToken(refreshToken)
          .build();

      return ResponseEntity.ok(response);
    } catch (NotFoundException e) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    } catch (Exception e) {
      return ResponseEntity.badRequest().build();
    }
  }

  @PostMapping("/refresh")
  public ResponseEntity<TokenResponse> refresh(@RequestBody RefreshRequest request) {
    try {
      String username = JwtUtil.validarToken(request.getRefreshToken());

      // Validar que el token sea de tipo refresh
      Claims claims = Jwts.parserBuilder()
          .setSigningKey(JwtUtil.getKey())
          .build()
          .parseClaimsJws(request.getRefreshToken())
          .getBody();

      if (!"refresh".equals(claims.get("type"))) {
        return ResponseEntity.badRequest().build();
      }

      String newAccessToken = JwtUtil.generarAccessToken(username);
      TokenResponse response = new TokenResponse(newAccessToken, request.getRefreshToken());

      return ResponseEntity.ok(response);
    } catch (Exception e) {
      return ResponseEntity.badRequest().build();
    }
  }

  @PostMapping("/register")
  public ResponseEntity<String> register(@RequestBody RegisterDto request) {

    if (request.getUsername() == null || request.getPassword() == null) {
      return ResponseEntity.badRequest().body("Faltan credenciales");
    }

    if (request.getNombre() == null
        || request.getApellido() == null
        || request.getFechaNacimiento() == null
        || request.getEmail() == null
        || request.getTelefono() == null) {
      return ResponseEntity.badRequest().body("Faltan campos de contribuyente");
    }

    try {
      loginService.crearUsuario(request);
      return ResponseEntity.ok("Usuario creado correctamente");
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(e.getMessage());
    }
  }

  @GetMapping("/user/roles-permisos")
  public ResponseEntity<UserRolesPermissionsDTO> getUserRolesAndPermissions(Authentication authentication) {

    try {
      if (authentication == null) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
      }

      String username = authentication.getName();

      UserRolesPermissionsDTO response = this.loginService.obtenerRolesYPermisosUsuario(username);

      return ResponseEntity.ok(response);
    } catch (NotFoundException e) {
      return ResponseEntity.notFound().build();
    } catch (Exception e) {
      return ResponseEntity.badRequest().build();
    }
  }

  @GetMapping("/user/nombre-apellido/{username}")
  public ResponseEntity<RegisterDto> getUserInfo(@PathVariable String username) {
    try {
      RegisterDto datos = this.loginService.conseguirDatosUsuario(username);
      return ResponseEntity.ok(datos);
    } catch (NotFoundException e) {
      return ResponseEntity.notFound().build();
    } catch (Exception e) {
      return ResponseEntity.badRequest().build();
    }
  }

  // ENDPOINT PARA TESTING DE ADMIN
  @GetMapping("/admin")
  public void testAdmin() {
    this.loginService.asignarRolAdminYPermisos("juancruz");
  }


}
