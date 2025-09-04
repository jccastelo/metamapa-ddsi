package ar.edu.utn.frba.dds.fuentedinamica.models.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Period;

@Entity
@Table(name = "contribuyente")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Contribuyente {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "nombre", nullable = false)
  private String nombre;

  @Column(name = "apellido", nullable = true)
  private String apellido;

  @Column(name = "fechaNacimiento", nullable = true)
  private LocalDate fechaNacimiento;

  @Column(name = "estaRegistrado")
  private Boolean estaRegistrado;

  public Contribuyente(String nombre, String apellido, LocalDate fechaNacimiento, Boolean estaRegistrado) {
    this.nombre = nombre;
    this.apellido = apellido;
    this.fechaNacimiento = fechaNacimiento;
    this.estaRegistrado = estaRegistrado;
  }

  public Integer edad() {
    return Period.between(this.fechaNacimiento, LocalDate.now()).getYears();
  }

}
