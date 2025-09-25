package ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.estrategiasFuenteEstatica;

import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.input.HechoFormatoOriginal;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Categoria;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.exceptions.ErrorImportacionCSVException;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.ubicacion.Ubicacion;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class EstrategiaCSV implements EstrategiaImportacionEstatica {

  private Archivo archivo;
  private Integer limiteDeRegistrosImportables;
  @Override
  public List<Hecho> leerArchivo(InputStream input) {
    List<Hecho> hechosImportados = new ArrayList<>();


    try (var reader = new java.io.InputStreamReader(input)) {
      CsvToBean<HechoFormatoOriginal> csvToBean = new CsvToBeanBuilder<HechoFormatoOriginal>(reader)
          .withType(HechoFormatoOriginal.class)
          .withIgnoreLeadingWhiteSpace(true)
          .withThrowExceptions(false)
          .build();

      int contador = 0;
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

      for (HechoFormatoOriginal hechoLeido : csvToBean) {
        Hecho hechoNuevo = ArmarHecho(hechoLeido, formatter);
        hechosImportados.add(hechoNuevo);
        contador++;
        if (limiteDeRegistrosImportables > 0 && contador >= limiteDeRegistrosImportables) break;
      }
    } catch (IOException e) {
      throw new RuntimeException("Error leyendo el archivo CSV", e);
    }

    return hechosImportados;
  }

  private Hecho ArmarHecho(HechoFormatoOriginal hechoLeido, DateTimeFormatter formatter) {
    Coordenadas coord = new Coordenadas(Double.parseDouble(hechoLeido.getLatitud()), Double.parseDouble(hechoLeido.getLongitud()));
    Ubicacion nuevaUbi = new Ubicacion(coord);
    Categoria nuevaCategoria = new Categoria(hechoLeido.getCategoria());
    Hecho hechoNuevo = new Hecho(hechoLeido.getTitulo());
    hechoNuevo.setUbicacion(nuevaUbi);
    hechoNuevo.setCategoria(nuevaCategoria);
    hechoNuevo.setFechaAcontecimiento(LocalDate.parse(hechoLeido.getFechaDelHecho(), formatter).atStartOfDay());
    hechoNuevo.setOrigen(Origen.DATASET);
    hechoNuevo.setArchivoOrigen(this.getArchivo());
    return hechoNuevo;
  }
}

