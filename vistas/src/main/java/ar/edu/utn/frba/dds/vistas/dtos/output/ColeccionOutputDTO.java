package ar.edu.utn.frba.dds.vistas.dtos.output;

import ar.edu.utn.frba.dds.vistas.dtos.FuenteDTO;
import ar.edu.utn.frba.dds.vistas.dtos.criteriosDePertenencia.CriterioPertenenciaDTO;

import java.util.ArrayList;
import java.util.List;
import lombok.Data;

@Data
public class ColeccionOutputDTO {
  private String id;
  private String nombre;
  private String descripcion;
  private List<CriterioPertenenciaDTO> criterios = new ArrayList<>();
  private List<FuenteDTO> fuentes = new ArrayList<>();
  private String algoritmoConsenso;
}
