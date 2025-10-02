package ar.edu.utn.frba.dds.fuenteestatica.services.impl;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.estrategiasFuenteEstatica.Archivo;
import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.fuenteestatica.models.repositories.IArchivoRepository;
import ar.edu.utn.frba.dds.fuenteestatica.models.repositories.IFuenteEstaticaRepository;
import ar.edu.utn.frba.dds.fuenteestatica.services.IFuenteEstaticaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.Fuente;

@Service
public class FuenteEstaticaService implements IFuenteEstaticaService {
  @Autowired
  private IFuenteEstaticaRepository repositorioDeFuentes;
  @Autowired
  private IArchivoRepository repositorioDeArchivos;

  public Fuente buscarPorID(Long id) {
    return repositorioDeFuentes.findById(id);
  }

  public ArchivoDto guardarArchivo(ArchivoDto archivo) {
    Archivo archivoPersistible = new Archivo(archivo.getNombre(), archivo.getTamanioEnBytes());

    if (!archivoPersistible.getNombre().contains(".csv")) {
      throw new RuntimeException("Tipo de archivo es invalido");
    } else {
      repositorioDeArchivos.save(archivoPersistible);
    }

    return archivo;
  }
}
