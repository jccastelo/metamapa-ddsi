package ar.edu.utn.frba.dds.vistas.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class GlobalExceptionHandler {

  /**
   * Captura todas las excepciones no manejadas y redirige a la página de error 500
   */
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

  /**
   * Captura excepciones de tipo RuntimeException específicamente
   */
  @ExceptionHandler(RuntimeException.class)
  public String handleRuntimeException(RuntimeException ex, HttpServletRequest request) {
    System.err.println("RuntimeException en " + request.getRequestURL() + ": " + ex.getMessage());
    ex.printStackTrace();
    return "error/500";
  }
}

