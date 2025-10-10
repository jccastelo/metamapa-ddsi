package ar.edu.utn.frba.dds.vistas.controllers;

import ar.edu.utn.frba.dds.vistas.dtos.auth.LoginRequest;
import ar.edu.utn.frba.dds.vistas.dtos.auth.RegisterRequest;
import ar.edu.utn.frba.dds.vistas.services.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

  @Autowired
  private LoginService loginService;

  @GetMapping("/login")
  public String login(Model model, @RequestParam(value = "error", required = false) String error) {
    model.addAttribute("loginRequest", new LoginRequest());
    if (error != null) {
      model.addAttribute("error", "Usuario o contraseña incorrectos");
    }
    return "iniciarSesion";
  }

  @GetMapping("/register")
  public String register(Model model) {
    model.addAttribute("registerRequest", new RegisterRequest());
    return "registarse";
  }

  @PostMapping("/register")
  public String registrarUsuario(@ModelAttribute("registerRequest") RegisterRequest request,
                                 Model model) {
    try {
      loginService.crearUsuario(request);
      return "redirect:/login";
    } catch (Exception e) {
      model.addAttribute("error", "Error al registrar: " + e.getMessage());
      return "registarse";
    }
  }
}
