package ar.edu.utn.frba.dds.servicioagregador.models.dtos.input;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.ContribuyenteDto;
import lombok.Data;
import java.util.List;

@Data
public class HechoInputDTO {
  private Long id; //Analizar que pasa si en la fuente tiene un ID igual a otro que ya utilizamos
  private String titulo;
  private String descripcion;
  private List<Long> categoriasId;
  private ContenidoMultimediaDto contenidoMultimedia;
  private Double latitud;
  private Double longitud;
  private String fechaAcontecimiento;
  private String fechaDeCarga;
  private String origen;
  private ContribuyenteDto contribuyente;
  private List<Long> etiquetasId;
  private String archivoOrigen;
}
