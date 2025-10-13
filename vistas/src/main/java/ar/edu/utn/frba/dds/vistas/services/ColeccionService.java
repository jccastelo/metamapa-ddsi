package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.dtos.ColeccionDto;
import ar.edu.utn.frba.dds.vistas.dtos.input.ColeccionInputDTO;
import ar.edu.utn.frba.dds.vistas.dtos.input.HechoInputDTO;
import java.util.List;

import ar.edu.utn.frba.dds.vistas.services.apiServices.AgregadorApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ColeccionService {

  @Autowired
  private AgregadorApiService agregadorApiService;

  public List<ColeccionDto> obtenerColecciones(){
    return this.agregadorApiService.obtenerColecciones();
  }

  public List<HechoInputDTO> obtenerHechosDeColeccion(String coleccionId){
   return this.agregadorApiService.obtenerHechosDeColeccion(coleccionId);
  }
}
