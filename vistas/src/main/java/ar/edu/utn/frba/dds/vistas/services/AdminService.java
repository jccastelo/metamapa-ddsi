package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.vistas.services.apiServices.EstaticaApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class AdminService {

  @Autowired
  private EstaticaApiService estaticaApiService;

  public ArchivoDto subirArchivo(MultipartFile file) {
    return this.estaticaApiService.postArchivo(file);
  }

}
