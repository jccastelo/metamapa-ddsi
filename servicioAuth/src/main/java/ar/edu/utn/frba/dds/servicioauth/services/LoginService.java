package ar.edu.utn.frba.dds.servicioauth.services;

import ar.edu.utn.frba.dds.servicioauth.exceptions.NotFoundException;
import ar.edu.utn.frba.dds.servicioauth.models.entities.Usuario;
import ar.edu.utn.frba.dds.servicioauth.models.repositories.UsuarioRepository;
import ar.edu.utn.frba.dds.servicioauth.utils.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {

  private final UsuarioRepository usuarioRepository;
  private final BCryptPasswordEncoder passwordEncoder;

  public LoginService(UsuarioRepository usuarioRepository) {
    this.usuarioRepository = usuarioRepository;
    this.passwordEncoder = new BCryptPasswordEncoder();
  }

  public Usuario autenticarUsuario(String username, String password) {
    Optional<Usuario> usuarioOpt = this.usuarioRepository.findUsuarioByUsername(username);

    if (usuarioOpt.isEmpty()) {
      throw new NotFoundException("Usuario", username);
    }

    Usuario usuario = usuarioOpt.get();

    // Verificar la contraseña usando BCrypt
    if (!passwordEncoder.matches(password, usuario.getContrasenia())) {
      throw new NotFoundException("Usuario", username);
    }

    return usuario;
  }

  public String generarAccessToken(String username) {
    return JwtUtil.generarAccessToken(username);
  }

  public String generarRefreshToken(String username) {
    return JwtUtil.generarRefreshToken(username);
  }

  public void crearUsuario(String username, String password) {
    if (this.usuarioRepository.existsByUsername(username)) {
      throw new RuntimeException("El usuario ya existe");
    }

    String hashedPassword = passwordEncoder.encode(password);

    Usuario usuario = Usuario.builder()
        .username(username)
        .contrasenia(hashedPassword)
        .build();

    this.usuarioRepository.save(usuario);
  }

}
