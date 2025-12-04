package ar.edu.utn.frba.dds.servicioagregador.config;

import ar.edu.utn.frba.dds.servicioagregador.filter.JwtAuthenticationFilter;
import ar.edu.utn.frba.dds.servicioagregador.services.AuthService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // Habilita @PreAuthorize en los controllers
public class SecurityConfig {

  private final AuthService authService;

  public SecurityConfig(AuthService authService) {
    this.authService = authService;
  }

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        // Deshabilitar CSRF (ya que es una API REST stateless)
        .csrf(csrf -> csrf.disable())

        // Sin sesiones (stateless)
        .sessionManagement(session ->
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

        // Configurar autorización de endpoints
        .authorizeHttpRequests(auth -> auth
            // Endpoints públicos de lectura (GET)
            .requestMatchers(HttpMethod.GET, "/servicioAgregacion/colecciones").permitAll()
            .requestMatchers(HttpMethod.GET, "/servicioAgregacion/colecciones/**").permitAll()
            .requestMatchers(HttpMethod.GET, "/servicioAgregacion/hechos").permitAll()
            .requestMatchers(HttpMethod.GET, "/servicioAgregacion/hechos/**").permitAll()
            .requestMatchers(HttpMethod.POST, "/servicioAgregacion/hechos/**").permitAll()
            .requestMatchers(HttpMethod.PUT, "/servicioAgregacion/hechos/**").permitAll()
            .requestMatchers(HttpMethod.GET, "/servicioAgregacion/categorias").permitAll()
            .requestMatchers(HttpMethod.GET, "/servicioAgregacion/categorias/**").permitAll()
            .requestMatchers(HttpMethod.GET, "/servicioAgregacion/solicitudes").permitAll()
            .requestMatchers(HttpMethod.GET, "/servicioAgregacion/solicitudes/**").permitAll()
            .requestMatchers(HttpMethod.POST, "/servicioAgregacion/solicitudes").permitAll()
            .requestMatchers(HttpMethod.POST, "/servicioAgregacion/solicitudes/**").permitAll()

            // Health checks públicos
            .requestMatchers("/health", "/actuator/health").permitAll()

            // Todos los demás endpoints requieren autenticación
            .anyRequest().authenticated()
        )

        // Agregar el filtro JWT antes del filtro de autenticación por defecto
        .addFilterBefore(
            new JwtAuthenticationFilter(authService),
            UsernamePasswordAuthenticationFilter.class
        );

    return http.build();
  }
}

