package ar.edu.utn.frba.dds.fuenteestatica.services.impl;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.estrategiasFuenteEstatica.Archivo;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.estrategiasFuenteEstatica.EstrategiaCSV;
import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.fuenteestatica.models.repositories.IArchivoRepository;
import ar.edu.utn.frba.dds.fuenteestatica.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuenteestatica.services.IArchivoService;
import ar.edu.utn.frba.dds.fuenteestatica.services.georef.ConversorCoordenadas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArchivoService implements IArchivoService {

  @Autowired
  private IHechoRepository  hechoRepository;
  @Autowired
  private IArchivoRepository   archivoRepository;
  @Autowired
  private ConversorCoordenadas conversorCoordenadas;


  @Override
  public ArchivoDto crearArchivo(MultipartFile file) {

    Archivo archivo = new Archivo();
    archivo.setNombre(file.getOriginalFilename());
    archivo.setTamanioEnBytes((int) file.getSize());
    this.archivoRepository.save(archivo);

    try (InputStream input = file.getInputStream()) {

      EstrategiaCSV estrategiaCSV = new EstrategiaCSV(archivo, 10000);

      List<Hecho> hechos = estrategiaCSV.leerArchivo(input);

      try {
        this.conversorCoordenadas.setearProvincias(hechos);
      } catch (Exception e) {
        throw new RuntimeException("Error al setear provincias desde Georef", e);
      }

      this.hechoRepository.saveAll(hechos);

    } catch (IOException e) {
      throw new RuntimeException("Error leyendo el archivo CSV", e);
    }

    return this.archivoToDto(archivo);

  }

  @Override
  public List<ArchivoDto> obtenerArchivos() {
    return this.archivoRepository.findAll()
        .stream()
        .map(this::archivoToDto)
        .collect(Collectors.toList());
  }

  private ArchivoDto archivoToDto(Archivo archivo) {
    ArchivoDto archivoDto = new ArchivoDto();
    archivoDto.setId(archivo.getId());
    archivoDto.setNombre(archivo.getNombre());
    archivoDto.setTamanioEnBytes(archivo.getTamanioEnBytes());
    return archivoDto;
  }
}
