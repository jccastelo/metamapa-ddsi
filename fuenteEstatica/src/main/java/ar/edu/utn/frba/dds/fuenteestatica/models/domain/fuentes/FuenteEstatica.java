package ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.estrategiasFuenteEstatica.EstrategiaImportacionEstatica;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter@Setter
@AllArgsConstructor
public class FuenteEstatica implements Fuente {

  private String rutaFuente;
  private EstrategiaImportacionEstatica estartegiaDeImportacion;
  private Long id;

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
