package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.dtos.ContribuyenteDto;
import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import ar.edu.utn.frba.dds.vistas.dtos.auth.RegisterRequest;
import ar.edu.utn.frba.dds.vistas.dtos.output.SolicitudEliminacionOutputDto;
import ar.edu.utn.frba.dds.vistas.services.apiServices.AgregadorApiService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.AuthApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HechoService {

  @Autowired
  private AgregadorApiService agregadorApiService;

  @Autowired
  private AuthApiService authApiService;


  public HechoDto obtenerHecho(String id) {
    return this.agregadorApiService.obtenerHecho(id);
  }

  public void enviarSolicitudEliminacion(String id, String username, String motivo) {

    RegisterRequest info = this.authApiService.conseguirNombreApellido(username);

    ContribuyenteDto contribuyente = new ContribuyenteDto();
    contribuyente.setNombre(info.getNombre());
    contribuyente.setApellido(info.getApellido());

    SolicitudEliminacionOutputDto solicitud = new SolicitudEliminacionOutputDto();
    solicitud.setContribuyente(contribuyente);
    solicitud.setHechoId(id);
    solicitud.setMotivo(motivo);

    this.agregadorApiService.enviarSolicitudEliminacion(solicitud);

  }


}
