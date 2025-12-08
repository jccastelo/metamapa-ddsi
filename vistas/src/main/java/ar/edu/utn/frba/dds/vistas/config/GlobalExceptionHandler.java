package ar.edu.utn.frba.dds.vistas.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class GlobalExceptionHandler {

  // errores de autenticación
  @ExceptionHandler(AuthenticationException.class)
  public void handleAuthenticationException(AuthenticationException ex) throws AuthenticationException {
    // Re-lanzo para que la maneje el filtro de Spring Security y aplique el LoginUrlAuthenticationEntryPoint
    throw ex;
  }

  // 403
  @ExceptionHandler(AccessDeniedException.class)
  public void handleAccessDeniedException(AccessDeniedException ex) throws AccessDeniedException {
    // Re-lanzo para que se aplique el accessDeniedHandler configurado en SecurityConfig
    throw ex;
  }

  //los demas
  @ExceptionHandler(Exception.class)
  public ModelAndView handleException(Exception ex, HttpServletRequest request) {
    ModelAndView mav = new ModelAndView();
    mav.addObject("exception", ex.getMessage());
    mav.addObject("url", request.getRequestURL());
    mav.setViewName("error/500");

    // Log del error (opcional pero recomendado)
    System.err.println("Error en " + request.getRequestURL() + ": " + ex.getMessage());
    ex.printStackTrace();

    return mav;
  }

  // runtime tambien
  @ExceptionHandler(RuntimeException.class)
  public String handleRuntimeException(RuntimeException ex, HttpServletRequest request) {
    System.err.println("RuntimeException en " + request.getRequestURL() + ": " + ex.getMessage());
    ex.printStackTrace();
    return "error/500";
  }
}
