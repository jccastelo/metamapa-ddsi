package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.dtos.input.ColeccionInputDTO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ColeccionService {

  @Autowired
  private ColeccionApiService coleccionApiService;

  public List<ColeccionInputDTO> obtenerColecciones(){
    return this.coleccionApiService.obtenerColecciones();
  }

}
