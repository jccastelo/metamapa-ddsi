package ar.edu.utn.frba.dds.servicioagregador.models.dtos.input;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.FuenteDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.criteriosDePertenencia.CriterioPertenenciaDTO;
import lombok.Data;

import java.util.List;

@Data
public class ColeccionInputDTO {
  private Long id;
  private String nombre;
  private String descripción;
  private List<CriterioPertenenciaDTO> criterios;
  private List<FuenteDTO> fuentes;
}
