package ar.edu.utn.frba.dds.servicioagregador.models.dtos.criteriosDePertenencia;

import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class CriterioCategoriaDTO extends CriterioPertenenciaDTO {
  private String tipo;
  Long categoriaId;
}
