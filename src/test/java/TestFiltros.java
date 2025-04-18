/*
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import domain.Hecho;
import domain.filtrosDeBusqueda.FiltroTexto;
import org.junit.jupiter.api.Test;

public class TestFiltros {

  @Test
  public void elTituloContieneTexto() {
    Hecho hecho = new Hecho();
    hecho.setTitulo("Chivilcoy en alerta por Emanación de gas tóxico");
    hecho.setDescripcion("Grave emanación de gas tóxico ocurrió en las ...");

    FiltroTexto filtro = new FiltroTexto("Alerta");

    assertTrue(filtro.cumpleFiltro(hecho));
  }

  @Test
  public void laDescripcionContieneTexto() {
    Hecho hecho = new Hecho();
    hecho.setTitulo("Fallo en vuelo deja múltiples daños en Belén");
    hecho.setDescripcion("Grave fallo en vuelo ocurrió en las inmediaciones ...");

    FiltroTexto filtro = new FiltroTexto("grave");

    assertTrue(filtro.cumpleFiltro(hecho));
  }

  @Test
  public void noContieneTexto() {
    Hecho hecho = new Hecho();
    hecho.setTitulo("Descarrilamiento de tren causa estragos en Puerto Iguazú");
    hecho.setDescripcion("Grave descarrilamiento de tren ocurrió en ...");

    FiltroTexto filtro = new FiltroTexto("avion");

    assertFalse(filtro.cumpleFiltro(hecho));
  }
}

 */