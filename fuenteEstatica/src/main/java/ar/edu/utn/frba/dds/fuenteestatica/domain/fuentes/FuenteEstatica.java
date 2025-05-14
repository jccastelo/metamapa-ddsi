package ar.edu.utn.frba.dds.fuenteestatica.domain.fuentes;

import ar.edu.utn.frba.dds.fuenteestatica.domain.Hecho;
import ar.edu.utn.frba.dds.fuenteestatica.domain.fuentes.estrategiasFuenteEstatica.EstrategiaImportacionEstatica;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter@Setter
@AllArgsConstructor
public class FuenteEstatica implements Fuente {

  private String rutaFuente;
  private EstrategiaImportacionEstatica estartegiaDeImportacion;

  public FuenteEstatica() {}
  @Override
  public List<Hecho> importarHechos() {
    return estartegiaDeImportacion.leerArchivo(this.rutaFuente);
  }

  @Override
  public String toString() {
    return "Estatica";
  }

}
