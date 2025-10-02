package ar.edu.utn.frba.dds.vistas.dtos.output;

import ar.edu.utn.frba.dds.vistas.dtos.FuenteDTO;
import ar.edu.utn.frba.dds.vistas.dtos.criteriosDePertenencia.CriterioPertenenciaDTO;
import java.util.List;
import lombok.Data;

@Data
public class ColeccionOutputDTO {
  private String id;
  private String nombre;
  private String descripcion;
  private List<CriterioPertenenciaDTO> criterios;
  private List<FuenteDTO> fuentes;
  private String algoritmoConsenso;
}
