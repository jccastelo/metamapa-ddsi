package ar.edu.utn.frba.dds.servicioauth.models.entities;

import ar.edu.utn.frba.dds.servicioauth.models.entities.usuario.Permiso;
import ar.edu.utn.frba.dds.servicioauth.models.entities.usuario.Rol;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "usuario")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Usuario {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "username")
  private String username;

  @Column(name = "contrasenia")
  private String contrasenia;

  @Column(name = "nombre")
  private String nombre;

  @Column(name = "apellido")
  private String apellido;

  @Column(name = "correo")
  private String correo;

  @Column(name = "telefono")
  private String telefono;

  @Column(name = "fecha_nacimiento")
  private LocalDate fechaNacimiento;

  @Enumerated(EnumType.STRING)
  @Column(name = "rol")
  private Rol rol;

  @ElementCollection(targetClass = Permiso.class, fetch = FetchType.EAGER)
  @Enumerated(EnumType.STRING)
  @CollectionTable(name = "usuario_permisos", joinColumns = @JoinColumn(name = "usuario_id"))
  @Column(name = "permiso")
  private List<Permiso> permisos;

  public void agregarPermiso(Permiso permiso) {
    this.permisos.add(permiso);
  }
}
