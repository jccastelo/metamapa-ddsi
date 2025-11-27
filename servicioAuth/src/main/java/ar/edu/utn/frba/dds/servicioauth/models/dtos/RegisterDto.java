package ar.edu.utn.frba.dds.servicioauth.models.dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class RegisterDto {
  private String id;
  private String username;
  private String password;
  private String nombre;
  private String apellido;
  private String email;
  private String telefono;
  private LocalDate fechaNacimiento;
}
