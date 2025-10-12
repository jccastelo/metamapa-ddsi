package ar.edu.utn.frba.dds.vistas.dtos.criteriosDePertenencia;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;

import java.time.LocalDateTime;

//@JsonTypeInfo(
//    use = JsonTypeInfo.Id.NAME,
//    include = JsonTypeInfo.As.PROPERTY,
//    property = "tipo"
//)
//@JsonSubTypes({
//    @JsonSubTypes.Type(value = CriterioCategoriaDTO.class, name = "categoria"),
//    @JsonSubTypes.Type(value = CriterioFechaDTO.class, name = "fecha"),
//    @JsonSubTypes.Type(value = CriterioUbicacionDTO.class, name = "ubicacion")
//})
@Data
public class CriterioPertenenciaDTO {
  private String tipo;
  private LocalDateTime fechaInicial;
  private LocalDateTime fechaFinal;
  private String categoria;
}