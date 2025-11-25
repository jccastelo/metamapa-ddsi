package ar.edu.utn.frba.dds.fuentedinamica.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContenidoMultimediaDto {
  private String id;
  private String path;
  private String descripcion;
  private String tipoContenido;
}
