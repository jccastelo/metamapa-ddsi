package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.dtos.CategoriaDto;
import ar.edu.utn.frba.dds.vistas.dtos.FiltrosDto;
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

  public List<ColeccionInputDTO> obtenerColecciones(){
    return this.agregadorApiService.obtenerColecciones();
  }

  public List<HechoInputDTO> obtenerHechosDeColeccion(String coleccionId, String modoNavegacion, FiltrosDto filtrosDto){
   return this.agregadorApiService.obtenerHechosDeColeccion(coleccionId, modoNavegacion, filtrosDto);
  }

  public List<CategoriaDto> obtenerCategorias(){
    return this.agregadorApiService.obtenerCategorias();
  }
}
