package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteProxyAdapter;
import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@DiscriminatorValue("proxy")
@Getter
@Setter
public class FuenteProxy extends Fuente {

  @OneToOne
  @JoinColumn(name = "proxy_id")
  private Proxy proxy;

  @Transient
  private FuenteProxyAdapter adapter;

  public FuenteProxy() {
    this.tipo = "proxy";
  }

  public FuenteProxy(FuenteProxyAdapter adapter) {
    this.tipo = "proxy";
    this.adapter = adapter;
  }

  public FuenteProxy(Proxy proxy, FuenteProxyAdapter adapter) {
    this.tipo = "proxy";
    this.proxy = proxy;
    this.adapter = adapter;
  }

  @Override
  public List<Hecho> importarHechos() {
    return this.adapter.importarHechos(this.proxy, this);
  }

  @Override
  public List<Hecho> importarHechosRecientes(LocalDateTime fecha) {
    return List.of();
  }

  @Override
  public void eliminarHecho(Hecho hecho) {
    this.adapter.eliminarHecho(hecho);
  }

  public void agregarProvincias(List<Hecho> hechos) {
    this.adapter.setearProvincias(hechos);
  }
}
