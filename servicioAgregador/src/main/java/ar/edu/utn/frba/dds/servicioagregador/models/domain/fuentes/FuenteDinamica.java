package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteDinamicaAdapter;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@DiscriminatorValue("dinamica")
@Getter
@Setter
public class FuenteDinamica extends Fuente {

  @Transient
  private FuenteDinamicaAdapter adapter;

  public FuenteDinamica() {
    this.tipo = "dinamica";
  }

  public FuenteDinamica(FuenteDinamicaAdapter adapter) {
    this.tipo = "dinamica";
    this.adapter = adapter;
  }

  @Override
  public List<Hecho> importarHechos(CriterioFuente criterio) {
    return this.adapter.importarHechos(this, criterio);
  }

  @Override
  public List<Hecho> importarHechosRecientes(LocalDateTime fecha) {
    return this.adapter.importarHechosRecientes(this, fecha);
  }

  @Override
  public void eliminarHecho(Hecho hecho) {
    this.adapter.eliminarHecho(hecho);
  }
}
