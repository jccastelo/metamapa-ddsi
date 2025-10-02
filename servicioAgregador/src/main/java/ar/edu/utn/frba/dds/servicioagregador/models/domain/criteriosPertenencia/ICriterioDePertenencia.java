package ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Table(name = "criterio")
@DiscriminatorColumn(name = "tipo")
public abstract class ICriterioDePertenencia {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  public Boolean cumpleCriterio(Hecho hecho) {
    return false;
  }
}