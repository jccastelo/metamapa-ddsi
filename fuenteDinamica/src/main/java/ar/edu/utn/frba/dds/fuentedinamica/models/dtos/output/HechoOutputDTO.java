package ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Categoria;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContribuyenteDto;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class HechoOutputDTO {
  private String id;
  private String titulo;
  private String descripcion;
  private List<String> categoriasId;
  private List<ContenidoMultimediaDto> contenidoMultimedia;
  private Double latitud;
  private Double longitud;
  private String provincia;
  private String localidad;
  private String calle;
  private Integer altura;
  private LocalDateTime fechaAcontecimiento;
  private LocalDateTime fechaDeCarga;
  private String origen;
  private ContribuyenteDto contribuyente;
  private List<String> etiquetasId;
  private Boolean estaEliminado;
}
