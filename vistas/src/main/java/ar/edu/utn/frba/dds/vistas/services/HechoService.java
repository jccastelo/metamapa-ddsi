package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.dtos.ContribuyenteDto;
import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import ar.edu.utn.frba.dds.vistas.dtos.SolicitudModificacionDto;
import ar.edu.utn.frba.dds.vistas.dtos.auth.RegisterRequest;
import ar.edu.utn.frba.dds.vistas.dtos.output.SolicitudEliminacionOutputDto;
import ar.edu.utn.frba.dds.vistas.services.apiServices.AgregadorApiService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.AuthApiService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.DinamicaApiService;
import ar.edu.utn.frba.dds.vistas.services.apiServices.ProxyApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class HechoService {

  @Autowired
  private AgregadorApiService agregadorApiService;

  @Autowired
  private DinamicaApiService dinamicaApiService;

  @Autowired
  private ProxyApiService proxyApiService;

  @Autowired
  private AuthApiService authApiService;


  public HechoDto obtenerHecho(String id) {
    try {
      return this.agregadorApiService.obtenerHecho(id);
    } catch (Exception e) {
      try {
        return this.proxyApiService.obtenerHecho(id);
      } catch (Exception ex) {
        throw new RuntimeException("Error al obtener hecho de ambas fuentes: " + e.getMessage() + " | " + ex.getMessage());
      }
    }
  }

  public void subirHecho(HechoDto hechoDto, String username) {

    ContribuyenteDto contribuyenteDto = new ContribuyenteDto();
    RegisterRequest info = this.authApiService.conseguirNombreApellido(username);
    contribuyenteDto.setNombre(info.getNombre());
    contribuyenteDto.setApellido(info.getApellido());
    contribuyenteDto.setFechaDeNacimiento(LocalDate.now()); // TODO -> deshardcodear pq está asi para pruebas
    hechoDto.setContribuyente(contribuyenteDto);

    this.dinamicaApiService.subirHecho(hechoDto);
  }

  public HechoDto obtenerHechoDinamico(String id) {
    return this.dinamicaApiService.obtenerHecho(id);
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

  public void enviarSolicitudModificacion(String id, HechoDto hechoDto, String username) {

    try {
      RegisterRequest info = this.authApiService.conseguirNombreApellido(username);

      ContribuyenteDto contribuyente = new ContribuyenteDto();
      contribuyente.setNombre(info.getNombre());
      contribuyente.setApellido(info.getApellido());
      contribuyente.setFechaDeNacimiento(LocalDate.now()); // TODO -> deshardcodear pq está asi para pruebas
      contribuyente.setEstaRegistrado(true);


      SolicitudModificacionDto solicitud = new SolicitudModificacionDto();
      solicitud.setIdHecho(id);
      solicitud.setHechoModificado(hechoDto);
      solicitud.setSolicitante(contribuyente);

      this.dinamicaApiService.enviarSolicitudModificacion(solicitud);

    } catch (Exception e) {
      throw new RuntimeException("Error al obtener datos del usuario: " + e.getMessage()); // todo -> not registrado exception
    }
  }


}
