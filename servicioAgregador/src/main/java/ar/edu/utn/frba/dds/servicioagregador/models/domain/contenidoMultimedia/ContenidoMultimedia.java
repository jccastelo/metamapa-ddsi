package ar.edu.utn.frba.dds.servicioagregador.models.domain.contenidoMultimedia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContenidoMultimedia {
  private String path;
  private String descripcion;
  private TipoContenido tipoContenido;

  public ContenidoMultimedia(String descripcion) {
    this.path = "";
    this.descripcion = descripcion;
    this.tipoContenido = null;
  }
}