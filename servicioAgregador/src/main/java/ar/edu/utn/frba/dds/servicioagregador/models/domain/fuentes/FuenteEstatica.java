package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteEstaticaAdapter;
import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@DiscriminatorValue("estatica")
@Getter
@Setter
public class FuenteEstatica extends Fuente {

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "archivo_id")
  private Archivo archivo;

  @Transient
  private FuenteEstaticaAdapter fuenteEstaticaAdapter;

  public FuenteEstatica() {
    this.tipo = "estatica";
  }

  public FuenteEstatica(FuenteEstaticaAdapter fuenteEstaticaAdapter) {
    this.tipo = "estatica";
    this.fuenteEstaticaAdapter = fuenteEstaticaAdapter;
  }

  public FuenteEstatica(Archivo archivo, FuenteEstaticaAdapter fuenteEstaticaAdapter) {
    this.tipo = "estatica";
    this.archivo = archivo;
    this.fuenteEstaticaAdapter = fuenteEstaticaAdapter;
  }

  @Override
  public List<Hecho> importarHechos() {
    return this.fuenteEstaticaAdapter.importarHechos(this.archivo, this);
  }

  @Override
  public List<Hecho> importarHechosRecientes(LocalDateTime fecha) {
    return this.fuenteEstaticaAdapter.importarHechosRecientes(this, fecha);
  }

  @Override
  public void eliminarHecho(Hecho hecho) {
    this.fuenteEstaticaAdapter.eliminarHecho(hecho);
  }

  public void agregarProvincias(List<Hecho> hechos) {
    this.fuenteEstaticaAdapter.setearProvincias(hechos);
  }
}
