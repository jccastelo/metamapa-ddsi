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

  private String pathArchivos;
  private Integer limiteDeRegistrosImportables;
  @Override
  public List<Hecho> leerArchivo() {
    List<Hecho> hechosImportados = new ArrayList<>();
    try (FileReader reader = new FileReader(pathArchivos)) {
      CsvToBean<HechoFormatoOriginal> csvToBean = new CsvToBeanBuilder<HechoFormatoOriginal>(reader)
          .withType(HechoFormatoOriginal.class)
          .withIgnoreLeadingWhiteSpace(true)
          .withThrowExceptions(false)
          .build();
      int contador = 0;

      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

      for (HechoFormatoOriginal hechoLeido : csvToBean) {

        Ubicacion nuevaUbi = new Ubicacion(Double.parseDouble(hechoLeido.getLatitud()),Double.parseDouble(hechoLeido.getLongitud()));
        Hecho hechoNuevo = new Hecho(hechoLeido.getTitulo());
        hechoNuevo.setUbicacion(nuevaUbi);
        hechoNuevo.setCategorias(List.of( new Categoria(hechoLeido.getCategoria()) ));
        hechoNuevo.setFechaAcontecimiento(LocalDate.parse(hechoLeido.getFechaDelHecho(),formatter));
        hechoNuevo.setOrigen(Origen.DATASET);

        //TODO Revisar si esto se ve bien, lo dudo pero es lo que hay hasta ahora.
        hechosImportados.add(hechoNuevo);
        contador++;
        if (contador >= limiteDeRegistrosImportables) break;
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return hechosImportados;
  }
}

