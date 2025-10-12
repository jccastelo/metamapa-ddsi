package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.vistas.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.vistas.dtos.ProxyDto;
import ar.edu.utn.frba.dds.vistas.dtos.output.ColeccionOutputDTO;
import ar.edu.utn.frba.dds.vistas.services.apiServices.AgregadorApiService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.EstaticaApiService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.ProxyApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class AdminService {

  @Autowired
  private EstaticaApiService estaticaApiService;

  @Autowired
  private ProxyApiService proxyApiService;

  @Autowired
  private AgregadorApiService agregadorApiService;

  public ArchivoDto subirArchivo(MultipartFile file) {
    return this.estaticaApiService.postArchivo(file);
  }

  public List<ArchivoDto> obtenerArchivos() {
    return this.estaticaApiService.obtenerArchivos();
  }

  public List<ProxyDto> obtenerProxies() {
    return this.proxyApiService.obtenerProxies();
  }

  public List<CategoriaDto> obtenerCategorias() {
    return this.agregadorApiService.obtenerCategorias();
  }

  public ColeccionOutputDTO crearColeccion(ColeccionOutputDTO coleccion) {
    return this.agregadorApiService.crearColeccion(coleccion);
  }

}
