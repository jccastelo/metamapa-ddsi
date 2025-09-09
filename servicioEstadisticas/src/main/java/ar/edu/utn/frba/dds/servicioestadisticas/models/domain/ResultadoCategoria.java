package ar.edu.utn.frba.dds.servicioestadisticas.models.domain;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ResultadoCategoria {
  private String categoria;
  private String provincia;
  private LocalDateTime timestamp;
}