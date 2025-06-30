package ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Hecho;
import ar.edu.utn.frba.dds.servicioagregador.models.domain.fuentes.adapters.FuenteEstaticaAdapter;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class FuenteEstatica implements Fuente {
  private String identificador;
  private String tipo;
  private Archivo archivo;
  private FuenteEstaticaAdapter fuenteEstaticaAdapter;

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
  public String getIdentificador() {
    return this.archivo != null ? this.tipo + "-" + this.archivo.getNombre() : this.tipo;
  }

  @Override
  public List<Hecho> importarHechos() {
    return this.fuenteEstaticaAdapter.importarHechos(this.archivo, this);
  }

  @Override
  public List<Hecho> importarHechosRecientes() {
    return this.fuenteEstaticaAdapter.importarHechosRecientes(this);
  }

  @Override
  public void eliminarHecho(Hecho hecho) {
    this.fuenteEstaticaAdapter.eliminarHecho(hecho);
  }
}
