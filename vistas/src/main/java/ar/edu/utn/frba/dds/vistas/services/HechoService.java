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
import java.util.List;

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
    HechoDto hechoDto;
    hechoDto = this.agregadorApiService.obtenerHecho(id);

    if (hechoDto == null || (hechoDto.getProxy() != null && hechoDto.getProxy().getNombre().equals("metamapa"))) {
      hechoDto = this.proxyApiService.obtenerHecho(id);
    }

    return hechoDto;
  }

  public void subirHecho(HechoDto hechoDto, String username) {

    ContribuyenteDto contribuyente = this.armarContribuyente(username);
    hechoDto.setContribuyente(contribuyente);

    this.dinamicaApiService.subirHecho(hechoDto);
  }

  public HechoDto obtenerHechoDinamico(String id) {
    return this.dinamicaApiService.obtenerHecho(id);
  }

  public void enviarSolicitudEliminacion(String id, String username, String motivo) {

    RegisterRequest info = this.authApiService.conseguirNombreApellido(username);

    ContribuyenteDto contribuyente = this.armarContribuyente(username);

    SolicitudEliminacionOutputDto solicitud = new SolicitudEliminacionOutputDto();
    solicitud.setContribuyente(contribuyente);
    solicitud.setHechoId(id);
    solicitud.setMotivo(motivo);

    this.agregadorApiService.enviarSolicitudEliminacion(solicitud);

  }

  public void enviarSolicitudModificacion(String id, HechoDto hechoDto, String username) {

    try {
      RegisterRequest info = this.authApiService.conseguirNombreApellido(username);

      ContribuyenteDto contribuyente = this.armarContribuyente(username);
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

  private ContribuyenteDto armarContribuyente(String username) {
    RegisterRequest info = this.authApiService.conseguirNombreApellido(username);

    ContribuyenteDto contribuyente = new ContribuyenteDto();
    contribuyente.setId(info.getId());
    contribuyente.setNombre(info.getNombre());
    contribuyente.setApellido(info.getApellido());
    contribuyente.setFechaDeNacimiento(info.getFechaNacimiento());
    contribuyente.setEstaRegistrado(true);

    return contribuyente;
  }


  public List<HechoDto> obtenerHechosRecientesPorCarga(int cantidad) {
    return this.agregadorApiService.obtenerHechosDestacados(cantidad, "CARGA");
  }

  public List<HechoDto> obtenerHechosRecientesPorAcontecimiento(int cantidad) {
    return this.agregadorApiService.obtenerHechosDestacados(cantidad, "ACONTECIMIENTO");
  }


}
