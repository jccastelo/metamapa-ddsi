package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteDinamicaAdapter;
import lombok.Data;
import java.util.List;

@Data
public class FuenteDinamica implements Fuente {
  private String id;
  private String tipo;
  private FuenteDinamicaAdapter adapter;

  public FuenteDinamica(FuenteDinamicaAdapter adapter) {
    this.tipo = "dinamica";
    this.adapter = adapter;
  }

  @Override
  public String getId() {
    return this.id;
  }

  @Override
  public List<Hecho> importarHechos() {
    return this.adapter.importarHechos(this);
  }

  @Override
  public List<Hecho> importarHechosRecientes() {
    return this.adapter.importarHechosRecientes(this);
  }

  @Override
  public void eliminarHecho(Hecho hecho) {
    this.adapter.eliminarHecho(hecho);
  }
}
