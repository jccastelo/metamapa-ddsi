package ar.edu.utn.frba.dds.servicioauth.models.dtos;

import ar.edu.utn.frba.dds.servicioauth.models.entities.usuario.Permiso;
import ar.edu.utn.frba.dds.servicioauth.models.entities.usuario.Rol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRolesPermissionsDTO {
  private String username;
  private Rol rol;
  private List<Permiso> permisos;
}