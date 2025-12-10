package ar.edu.utn.frba.dds.vistas.dtos;

import ar.edu.utn.frba.dds.vistas.dtos.criteriosDePertenencia.CriterioDto;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ColeccionDto {
  private String id;
  private String nombre;
  private String descripcion;
  private List<CriterioDto> criterios = new ArrayList<>();
  private List<FuenteDTO> fuentes = new ArrayList<>();
  private String algoritmoConsenso;
  private int tamanio;
  private Boolean fuentesCambiadas = false;
}
