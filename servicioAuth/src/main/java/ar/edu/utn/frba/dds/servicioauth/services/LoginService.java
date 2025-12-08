package ar.edu.utn.frba.dds.servicioauth.services;

import ar.edu.utn.frba.dds.servicioauth.exceptions.NotFoundException;
import ar.edu.utn.frba.dds.servicioauth.models.dtos.RegisterDto;
import ar.edu.utn.frba.dds.servicioauth.models.dtos.UserRolesPermissionsDTO;
import ar.edu.utn.frba.dds.servicioauth.models.entities.Pais;
import ar.edu.utn.frba.dds.servicioauth.models.entities.Usuario;
import ar.edu.utn.frba.dds.servicioauth.models.entities.usuario.Permiso;
import ar.edu.utn.frba.dds.servicioauth.models.entities.usuario.Rol;
import ar.edu.utn.frba.dds.servicioauth.models.repositories.UsuarioRepository;
import ar.edu.utn.frba.dds.servicioauth.utils.JwtUtil;
import com.fasterxml.jackson.databind.ser.std.StdKeySerializers;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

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

  public void crearUsuario(RegisterDto request) {
    if (this.usuarioRepository.existsByUsername(request.getUsername())) {
      throw new RuntimeException("El usuario ya existe");
    }

    String hashedPassword = passwordEncoder.encode(request.getPassword());

    Usuario usuario = Usuario.builder()
        .username(request.getUsername())
        .contrasenia(hashedPassword)
        .nombre(request.getNombre())
        .apellido(request.getApellido())
        .correo(request.getEmail())
        .telefono(request.getTelefono())
        .fechaNacimiento(request.getFechaNacimiento())
        .rol(Rol.CONTRIBUYENTE)
        .build();

    this.usuarioRepository.save(usuario);
  }

  public UserRolesPermissionsDTO obtenerRolesYPermisosUsuario(String username) {
    Optional<Usuario> usuarioOpt = this.usuarioRepository.findUsuarioByUsername(username);

    if (usuarioOpt.isEmpty()) {
      throw new NotFoundException("Usuario", username);
    }

    Usuario usuario = usuarioOpt.get();

    return UserRolesPermissionsDTO.builder()
        .username(usuario.getUsername())
        .rol(usuario.getRol())
        .permisos(usuario.getPermisos())
        .build();
  }

  public RegisterDto conseguirDatosUsuario(String username) {
    Optional<Usuario> usuarioOpt = this.usuarioRepository.findUsuarioByUsername(username);

    if (usuarioOpt.isEmpty()) {
      throw new NotFoundException("Usuario", username);
    }

    Usuario usuario = usuarioOpt.get();

    RegisterDto registerDto = new RegisterDto();
    registerDto.setId(usuario.getId());
    registerDto.setUsername(usuario.getUsername());
    registerDto.setNombre(usuario.getNombre());
    registerDto.setApellido(usuario.getApellido());
    registerDto.setFechaNacimiento(usuario.getFechaNacimiento());
    return registerDto;
  }

  public void asignarRolAdminYPermisos(String username) {
    Optional<Usuario> usuarioOpt = this.usuarioRepository.findUsuarioByUsername(username);

    if (usuarioOpt.isEmpty()) {
      throw new NotFoundException("Usuario", username);
    }

    Usuario usuario = usuarioOpt.get();

    usuario.setRol(Rol.ADMINISTRADOR);

    List<Permiso> permisos = List.of(Permiso.CREAR_COLECCION,
                                    Permiso.EDITAR_COLECCION,
                                    Permiso.ELIMINAR_COLECCION,
                                    Permiso.GESTIONAR_ELIMINACIONES,
                                    Permiso.GESTIONAR_MODIFICACIONES,
                                    Permiso.IMPORTAR_ARCHIVO);

    permisos.forEach(usuario::agregarPermiso);

    this.usuarioRepository.save(usuario);
  }

}
