package ar.edu.utn.frba.dds.servicioagregador.filter;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.auth.UserRolesPermissionsDTO;
import ar.edu.utn.frba.dds.servicioagregador.services.AuthService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Filtro que valida el JWT consultando al servicio de autenticación
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

  private final AuthService authService;

  public JwtAuthenticationFilter(AuthService authService) {
    this.authService = authService;
  }

  @Override
  protected void doFilterInternal(HttpServletRequest request,
                                  HttpServletResponse response,
                                  FilterChain filterChain) throws ServletException, IOException {

    String header = request.getHeader("Authorization");

    if (header != null && header.startsWith("Bearer ")) {
      String token = header.substring(7);

      try {
        // Consultar al servicio de auth para validar el token
        UserRolesPermissionsDTO userData = authService.obtenerRolesPermisos(token);

        // Crear authorities para Spring Security
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();

        // Agregar el rol como ROLE_XXX (convención de Spring Security)
        authorities.add(new SimpleGrantedAuthority("ROLE_" + userData.getRol().name()));

        // Agregar cada permiso como authority
        userData.getPermisos().forEach(permiso ->
            authorities.add(new SimpleGrantedAuthority(permiso.name()))
        );

        // Crear el authentication token
        var auth = new UsernamePasswordAuthenticationToken(
            userData.getUsername(),
            null,
            authorities
        );

        // Guardar en el contexto de seguridad
        SecurityContextHolder.getContext().setAuthentication(auth);

      } catch (Exception e) {
        System.err.println("Error validando token: " + e.getMessage());
        response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token inválido o expirado");
        return;
      }
    }

    filterChain.doFilter(request, response);
  }

  // x si necesitamos :p
  @Override
  protected boolean shouldNotFilter(HttpServletRequest request) {
    String path = request.getRequestURI();
    return path.equals("/health") || path.equals("/actuator/health");
  }
}

