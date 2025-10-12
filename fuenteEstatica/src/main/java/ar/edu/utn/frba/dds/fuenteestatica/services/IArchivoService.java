package ar.edu.utn.frba.dds.fuenteestatica.services;

import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.ArchivoDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IArchivoService {
  public ArchivoDto crearArchivo(MultipartFile file);
  List<ArchivoDto> obtenerArchivos();
}
