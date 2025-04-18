import static org.junit.jupiter.api.Assertions.assertTrue;

import domain.Categoria;
import domain.Hecho;
import domain.criteriosPertenencia.CriterioCategoria;
import domain.criteriosPertenencia.CriterioDePertenencia;
import domain.origen.Origen;
import domain.ubicacion.Ubicacion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

public class TestCriterios {
  private Hecho hecho;

  @BeforeEach
  public void init() {
    Ubicacion ubicacion = new Ubicacion(-10.3214, 54.1233);
    LocalDate fecha = LocalDate.of(2025, 4, 17);
    this.hecho = new Hecho("Desastre", ubicacion, fecha, Origen.DATASET);
  }


  @Test
  @DisplayName("El hecho 'Desastre' cumple con el criterio de categoría")
  public void cumpleCriterioCategoria() {
    Categoria categoriaDesastre = new Categoria("Desastres naturales");
    this.hecho.agregarCategoria(categoriaDesastre);
    CriterioDePertenencia criterio = new CriterioCategoria(categoriaDesastre);
    assertTrue(criterio.cumpleCriterio(this.hecho));
  }
}
