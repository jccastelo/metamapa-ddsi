package domain.fuentes.estrategiasFuenteEstatica;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import domain.Categoria;
import domain.Hecho;
import domain.origen.Origen;
import domain.ubicacion.Ubicacion;
import java.io.FileReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EstrategiaCSV implements EstrategiaImportacionEstatica{

  private Archivo archivo;
  private Integer limiteDeRegistrosImportables;
  @Override
  public List<Hecho> leerArchivo(String rutaFuente) {
    List<Hecho> hechosImportados = new ArrayList<>();
    String rutaCompleta = rutaFuente + "/" + archivo.getNombre();
    try (FileReader reader = new FileReader(rutaCompleta)) {
      CsvToBean<HechoFormatoOriginal> csvToBean = new CsvToBeanBuilder<HechoFormatoOriginal>(reader)
          .withType(HechoFormatoOriginal.class)
          .withIgnoreLeadingWhiteSpace(true)
          .withThrowExceptions(false)
          .build();
      int contador = 0;

      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

      for (HechoFormatoOriginal hechoLeido : csvToBean) {

        Ubicacion nuevaUbi = new Ubicacion(Double.parseDouble(hechoLeido.getLatitud()),Double.parseDouble(hechoLeido.getLongitud()));
        Categoria nuevaCategoria = new Categoria(hechoLeido.getCategoria());
        Hecho hechoNuevo = new Hecho(hechoLeido.getTitulo());
        hechoNuevo.setUbicacion(nuevaUbi);
        hechoNuevo.setCategorias(List.of(nuevaCategoria));
        hechoNuevo.setFechaAcontecimiento(LocalDate.parse(hechoLeido.getFechaDelHecho(),formatter));
        hechoNuevo.setOrigen(Origen.DATASET);
        hechoNuevo.setArchivoOrigen(this.getArchivo());

        hechosImportados.add(hechoNuevo);
        contador++;
        if (limiteDeRegistrosImportables > 0 && contador >= limiteDeRegistrosImportables) break;
      }
    } catch (Exception e) {
      throw new RuntimeException(e);
      //todo Hacer manejo de excepciones personalizado, no hacer el trow si no catchearla
    }
    return hechosImportados;
  }
}

