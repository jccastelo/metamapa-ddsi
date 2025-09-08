package ar.edu.utn.frba.dds.servicioagregador.services.normalizacion;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Categoria;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.ICategoriaRepository;
import ar.edu.utn.frba.dds.servicioagregador.services.INormalizadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.format.DateTimeFormatter;

@Service
public class NormalizadorService implements INormalizadorService {

  @Autowired
  private DiccionarioNormalizacion diccionario;

  private static final DateTimeFormatter FORMATO_ESTANDAR =
      DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

  @Override
  public String normalizarCategoria(String nombre) {
    if (nombre == null) {
      return null;
    }

    return this.diccionario.normalizar("categorias", nombre);
  }

  @Override
  public String normalizarProvincia(String provincia) {
    if (provincia == null) {
      return null;
    }

    return this.diccionario.normalizar("provincias", provincia);
  }

  @Override
  public String normalizarPais(String pais) {
    if (pais == null) {
      return null;
    }

    return this.diccionario.normalizar("paises", pais);
  }

  @Override
  public String normalizarLocalidad(String localidad) {
    if (localidad == null) {
      return null;
    }

    return this.diccionario.normalizar("localidades", localidad);
  }
}
