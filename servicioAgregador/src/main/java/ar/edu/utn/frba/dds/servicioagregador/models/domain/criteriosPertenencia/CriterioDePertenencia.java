package ar.edu.utn.frba.dds.servicioagregador.models.domain.criteriosPertenencia;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.CriterioFuente;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "criterio_de_pertenencia")
@AllArgsConstructor
@Setter
@Getter
public class CriterioDePertenencia {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
  @JoinColumn(name = "criterio_pertenencia_id")
  private List<ICriterioDePertenencia> criterios;

  @Column(name = "fueModificado")
  private Boolean fueModificado;

  public CriterioDePertenencia() {
    this.criterios = new ArrayList<>();
    this.fueModificado = false;
  }

  public void agregarCriterio(ICriterioDePertenencia criterio) {
    this.criterios.add(criterio);
    this.fueModificado = true;
  }

  public void removerCriterio(ICriterioDePertenencia criterio) {
    this.criterios.remove(criterio);
    this.fueModificado = true;
  }

  public Boolean cumpleCriterios(Hecho hecho) {
    return this.criterios
        .stream()
        .allMatch(criterio -> criterio.cumpleCriterio(hecho));
  }

  public CriterioFuente armarCriterioFuente() {
    CriterioFuente criterioFuente = new CriterioFuente();

    this.getCriterios().forEach(criterio -> {
      if (criterio instanceof CriterioCategoria) {
        criterioFuente.setCategoria(((CriterioCategoria) criterio).getCategoria().getNombre());
      } else if (criterio instanceof CriterioFecha) {
        var rango = ((CriterioFecha) criterio).getRangoFechas();
        criterioFuente.setFechaDesde(rango.getFechaInicial());
        criterioFuente.setFechaHasta(rango.getFechaFinal());
      } else if (criterio instanceof CriterioUbicacion) {
        if (((CriterioUbicacion) criterio).getProvincia() != null) {
          criterioFuente.setProvincia(((CriterioUbicacion) criterio).getProvincia());
        }
        if (((CriterioUbicacion) criterio).getLocalidad() != null) {
          criterioFuente.setLocalidad(((CriterioUbicacion) criterio).getLocalidad());
        }
      }
    });

    return criterioFuente;
  }
}
