package ar.edu.utn.frba.dds.servicioauth.models.repositories;

import ar.edu.utn.frba.dds.servicioauth.models.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String> {

  Optional<Usuario> findUsuarioByUsername(String username);

  Boolean existsByUsername(String username);

}
