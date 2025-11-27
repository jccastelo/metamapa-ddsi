package ar.edu.utn.frba.dds.fuentedinamica.models.dtos;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EstadoRevisionDto {
  private String id;
  private String estadoRevision;
  private AdministradorDto quienReviso;
  private LocalDateTime fechaDeRevision;
  private String comentarioSugerencia;
}
