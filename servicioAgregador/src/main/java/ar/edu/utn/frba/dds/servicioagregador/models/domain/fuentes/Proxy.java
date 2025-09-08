package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "proxy")
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Proxy {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  String id;

  @Column(name = "nombre")
  String nombre;

  public Proxy(String nombre) {
    this.nombre = nombre;
  }
}
