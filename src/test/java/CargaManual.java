import domain.Categoria;
import domain.Coleccion;
import domain.Hecho;
import domain.fuentes.FuenteEstatica;
import domain.origen.Origen;
import domain.ubicacion.Ubicacion;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;

public class CargaManual {
  @Test
  public void sePuedeCrearColeccionManualYAgregarHechos() {

    Coleccion coleccion = new Coleccion("Colección prueba");
    coleccion.setDescripcion("Esto es una prueba");
    coleccion.setFuentes(List.of(new FuenteEstatica()));
    //agregar el criterio

    Hecho hecho1 = new Hecho("Caída de aeronave impacta en Olavarría");
    hecho1.setCategorias(List.of(new Categoria("Caída de aeronave")));
    hecho1.setDescripcion("Grave caída de aeronave ocurrió en las inmediaciones de Olavarría, Buenos Aires. El incidente provocó pánico entre los residentes locales. Voluntarios de diversas organizaciones se han sumado a las tareas de auxilio.");
    hecho1.setUbicacion(new Ubicacion(-36.868375, -60.343297));
    hecho1.setFechaAcontecimiento(LocalDate.of(2001, 11, 29));
    hecho1.setOrigen(Origen.MANUAL);

    Hecho hecho2 = new Hecho("Serio incidente: Accidente con maquinaria industrial en Chos Malal, Neuquén");
    hecho2.setDescripcion("Un grave accidente con maquinaria industrial se registró en Chos Malal, Neuquén. El incidente dejó a varios sectores sin comunicación. Voluntarios de diversas organizaciones se han sumado a las tareas de auxilio");
    hecho2.setCategorias(List.of(new Categoria("Accidente con maquinaria industrial")));
    hecho2.setUbicacion(new Ubicacion(-37.345571, -70.241485));
    hecho2.setFechaAcontecimiento(LocalDate.of(2001, 8, 16));
    hecho2.setOrigen(Origen.MANUAL);

    Hecho hecho3 = new Hecho("Caída de aeronave impacta en Venado Tuerto, Santa Fe");
    hecho3.setDescripcion("Grave caída de aeronave ocurrió en las inmediaciones de Venado Tuerto, Santa Fe. El incidente destruyó viviendas y dejó a familias evacuadas. Autoridades nacionales se han puesto a disposición para brindar asistencia");
    hecho3.setCategorias(List.of(new Categoria("Caída de aeronave")));
    hecho3.setUbicacion(new Ubicacion(-33.768051, -61.921032));
    hecho3.setFechaAcontecimiento(LocalDate.of(2008, 8, 8));
    hecho3.setOrigen(Origen.MANUAL);

    Hecho hecho4 = new Hecho("Accidente en paso a nivel deja múltiples daños en Pehuajó, Buenos Aires");
    hecho4.setDescripcion("Grave accidente en paso a nivel ocurrió en las inmediaciones de Pehuajó, Buenos Aires. El incidente generó preocupación entre las autoridades provinciales. El Ministerio de Desarrollo Social está brindando apoyo a los damnificados.");
    hecho4.setCategorias(List.of(new Categoria("Accidente en paso a nivel")));
    hecho4.setUbicacion(new Ubicacion(-35.855811, -61.940589));
    hecho4.setFechaAcontecimiento(LocalDate.of(2020, 1, 27));
    hecho4.setOrigen(Origen.MANUAL);

    Hecho hecho5 = new Hecho("Devastador Derrumbe en obra en construcción afecta a Presidencia Roque Sáenz Peña");
    hecho5.setDescripcion("Un grave derrumbe en obra en construcción se registró en Presidencia Roque Sáenz Peña, Chaco. El incidente generó preocupación entre las autoridades provinciales. El intendente local se ha trasladado al lugar para supervisar las operaciones.");
    hecho5.setCategorias(List.of(new Categoria("Derrumbe en obra en construcción")));
    hecho5.setUbicacion(new Ubicacion(-26.78008, -60.45872));
    hecho5.setFechaAcontecimiento(LocalDate.of(2016, 6, 4));
    hecho5.setOrigen(Origen.MANUAL);

    coleccion.setHechos(List.of(hecho1, hecho2, hecho3, hecho4, hecho5));

    System.out.println(coleccion);
    System.out.println(coleccion.getHechos());

    //Un hecho Puntual
    //System.out.println("Primer Hecho: ");
    //System.out.println(coleccion.getListaDeHechos().get(0));

    Assertions.assertEquals(5, coleccion.getHechos().size());
  }
}