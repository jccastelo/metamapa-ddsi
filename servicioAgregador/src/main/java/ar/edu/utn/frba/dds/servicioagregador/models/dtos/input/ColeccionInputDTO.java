package ar.edu.utn.frba.dds.servicioagregador.models.dtos.input;

import ar.edu.utn.frba.dds.servicioagregador.models.dtos.FuenteDTO;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.criteriosDePertenencia.CriterioDto;
import lombok.Data;

import java.util.List;

@Data
public class ColeccionInputDTO {
  private String id;
  private String nombre;
  private String descripcion;
  private List<CriterioDto> criterios;
  private List<FuenteDTO> fuentes;
  private String algoritmoConsenso;
  private int tamanio;
  private Boolean fuentesCambiadas;
}
