package ar.edu.utn.frba.dds.servicioauth;

import ar.edu.utn.frba.dds.servicioauth.exceptions.NotFoundException;
import ar.edu.utn.frba.dds.servicioauth.models.entities.Usuario;
import ar.edu.utn.frba.dds.servicioauth.models.entities.usuario.Permiso;
import ar.edu.utn.frba.dds.servicioauth.models.entities.usuario.Rol;
import ar.edu.utn.frba.dds.servicioauth.models.repositories.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class ServicioAuthApplicationTests {

  @Autowired
  private UsuarioRepository usuarioRepository;

  @Test
  void testAdmin() {
    Optional<Usuario> usuarioOpt = this.usuarioRepository.findUsuarioByUsername("bdeangelis");

    if (usuarioOpt.isEmpty()) {
      throw new NotFoundException("Usuario", "juancruz");
    }

    Usuario usuario = usuarioOpt.get();

    usuario.setRol(Rol.ADMINISTRADOR);

    List<Permiso> permisos = List.of(Permiso.CREAR_COLECCION,
                                    Permiso.EDITAR_COLECCION,
                                    Permiso.ELIMINAR_COLECCION,
                                    Permiso.GESTIONAR_ELIMINACIONES,
                                    Permiso.GESTIONAR_MODIFICACIONES,
                                    Permiso.IMPORTAR_ARCHIVO);

    usuario.setPermisos(permisos);

    this.usuarioRepository.save(usuario);
  }

}
