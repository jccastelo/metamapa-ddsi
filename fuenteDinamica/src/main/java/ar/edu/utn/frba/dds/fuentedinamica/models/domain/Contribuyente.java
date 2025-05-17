package ar.edu.utn.frba.dds.fuentedinamica.models.domain;

import java.time.LocalDate;
import java.time.Period;

public class Contribuyente {
  private String nombre;
  private String apellido;
  private LocalDate fechaNacimiento;
  private boolean EstaRegistrado;

  public Contribuyente(String nombre, String apellido, Integer edad) {
    this.nombre = nombre;
    this.apellido = apellido;
    this.fechaNacimiento = fechaNacimiento;
  }

  public Integer edad() {
    return Period.between(this.fechaNacimiento, LocalDate.now()).getYears();
  }
   public boolean getEstaRegistrado() {
    return this.EstaRegistrado;
  }
}
