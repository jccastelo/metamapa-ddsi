package ar.edu.utn.frba.dds.vistas.services.apiServices;

import ar.edu.utn.frba.dds.vistas.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.vistas.services.internal.WebApiCallerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class EstaticaApiService {

  private String urlestatica;
  private final WebApiCallerService webApiCallerService;

  public EstaticaApiService(@Value("${url.fuente.estatica}") String urlestatica,
                            WebApiCallerService webApiCallerService) {
    this.urlestatica = urlestatica;
    this.webApiCallerService = webApiCallerService;
  }

  public ArchivoDto postArchivo(MultipartFile archivo) {
    return this.webApiCallerService.postMultipart(this.urlestatica + "/archivos", archivo, ArchivoDto.class);
  }

  public ArchivoDto postArchivoFromBytes(byte[] bytes, String filename) {
    return this.webApiCallerService.postMultipartFromBytes(this.urlestatica + "/archivos", bytes, filename, ArchivoDto.class);
  }

  public List<ArchivoDto> obtenerArchivos() {
    return this.webApiCallerService.getList(this.urlestatica + "/archivos", ArchivoDto.class);
  }

}
