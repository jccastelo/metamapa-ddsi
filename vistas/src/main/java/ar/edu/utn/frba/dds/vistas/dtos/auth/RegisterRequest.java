package ar.edu.utn.frba.dds.vistas.dtos.auth;

import lombok.Data;

@Data
public class RegisterRequest {
  private String username;
  private String password;
  private String nombre;
  private String apellido;
  private String email;
  private String telefono;
  private String pais;
}
