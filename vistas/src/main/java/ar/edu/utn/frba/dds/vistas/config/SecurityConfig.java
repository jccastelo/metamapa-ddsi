package ar.edu.utn.frba.dds.vistas.config;

import ar.edu.utn.frba.dds.vistas.dtos.auth.usuario.Rol;
import ar.edu.utn.frba.dds.vistas.providers.CustomAuthProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.security.web.savedrequest.HttpSessionRequestCache;
import org.springframework.security.web.savedrequest.SavedRequest;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;

import java.io.IOException;

@EnableMethodSecurity
@Configuration
public class SecurityConfig {

  @Bean
  public AuthenticationManager authManager(
      HttpSecurity http,
      CustomAuthProvider provider
  ) throws Exception {
    return http
        .getSharedObject(AuthenticationManagerBuilder.class)
        .authenticationProvider(provider)
        .build();
  }

  @Bean
  public SavedRequestAwareAuthenticationSuccessHandler savedRequestAwareAuthenticationSuccessHandler() {
    return new SavedRequestAwareAuthenticationSuccessHandler() {
      private final HttpSessionRequestCache requestCache = new HttpSessionRequestCache();

      @Override
      public void onAuthenticationSuccess(HttpServletRequest request,
                                          HttpServletResponse response,
                                          Authentication authentication)
          throws ServletException, IOException {
        // 1) Si el formulario envió un parámetro "redirect", usarlo (si es seguro)
        String redirectParam = request.getParameter("redirect");
        if (redirectParam != null && !redirectParam.isBlank()) {
          String host = request.getScheme() + "://" + request.getServerName();
          if (!((request.getServerPort() == 80 && "http".equalsIgnoreCase(request.getScheme())) ||
              (request.getServerPort() == 443 && "https".equalsIgnoreCase(request.getScheme())))) {
            host += ":" + request.getServerPort();
          }

          String path = redirectParam;
          if (redirectParam.startsWith(host)) {
            path = redirectParam.substring(host.length());
          }

          // Ignorar redirecciones hacia /login o /register para no causar bucles
          if (!path.startsWith("/login") && !path.startsWith("/register")) {
            if (redirectParam.startsWith(host) || redirectParam.startsWith("/")) {
              getRedirectStrategy().sendRedirect(request, response, redirectParam);
              return;
            }
          }
        }

        // 2) Si existe un SavedRequest (accedió a recurso protegido), usarlo
        SavedRequest savedRequest = requestCache.getRequest(request, response);
        if (savedRequest != null) {
          super.onAuthenticationSuccess(request, response, authentication);
          return;
        }

        // 3) Fallback: comportamiento por defecto (/home)
        setDefaultTargetUrl("/home");
        super.onAuthenticationSuccess(request, response, authentication);
      }
    };
  }

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf
            .ignoringRequestMatchers("/register", "/admin/archivo", "/hechos/subir")
        )
        .authorizeHttpRequests(auth -> auth
            // Recursos estáticos y login público
            .requestMatchers(
                "/",
                "/home",
                "/login",
                "/register",
                "/css/**",
                "/js/**",
                "/images/**",
                "/visualizarHechos",
                "/visualizarHechos/**",
                "/legales",
                "/hechos/**",
                "/error/**",
                "/estadisticas/**"
            ).permitAll()
            // ROLES
            .requestMatchers(
                "/admin",
                "/admin/archivo",
                "/admin/crearColeccion",
                "/admin/editarColeccion",
                "/admin/eliminarColeccion",
                "/admin/gestionEdicion",
                "/admin/gestionEliminacion"
            ).hasRole(Rol.ADMINISTRADOR.name())
            // Lo demás requiere autenticación
            .anyRequest().authenticated()
        )
        .formLogin(form -> form
            .loginPage("/login")
            .permitAll()
            .successHandler(savedRequestAwareAuthenticationSuccessHandler())
            .failureUrl("/login?error=true")
        )
        .logout(logout -> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/login?logout")
            .permitAll()
        )
        .exceptionHandling(ex -> ex
            // Usuario no autenticado → redirigir a login (y guardar la request)
            .authenticationEntryPoint(new LoginUrlAuthenticationEntryPoint("/login"))
            // Usuario autenticado pero sin permisos → redirigir a página de error
            .accessDeniedHandler((request, response, accessDeniedException) ->
                response.sendRedirect("/error/403")
            )
        );

    return http.build();
  }
}