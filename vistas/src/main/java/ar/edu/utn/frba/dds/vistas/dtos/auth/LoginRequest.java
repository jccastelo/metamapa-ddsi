package ar.edu.utn.frba.dds.vistas.dtos.auth;

import lombok.Data;

@Data
public class LoginRequest {
  private String username;
  private String password;
}
