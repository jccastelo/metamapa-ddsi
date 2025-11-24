package ar.edu.utn.frba.dds.vistas.services.mapper;

import ar.edu.utn.frba.dds.vistas.dtos.HechoDto;
import ar.edu.utn.frba.dds.vistas.dtos.HechoDtoSubir;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class HechoDtoSubirMapper {

  public HechoDto mappearDto(HechoDtoSubir hechoDtoSubir) {
    HechoDto hechoDto = new HechoDto();

    if (hechoDtoSubir.getId() != null) {
      hechoDto.setId(hechoDtoSubir.getId());
    }

    hechoDto.setTitulo(hechoDtoSubir.getTitulo());

    if (hechoDtoSubir.getDescripcion() != null) {
      hechoDto.setDescripcion(hechoDtoSubir.getDescripcion());
    }

    if (hechoDtoSubir.getCategoria() != null) {
      hechoDto.setCategoria(hechoDtoSubir.getCategoria());
    }

    if (hechoDtoSubir.getContenidoMultimedia() != null) {
      hechoDtoSubir.getContenidoMultimedia().forEach(contenidoMultimedia -> {
        System.out.println("estoy en el mapper :)");
        System.out.println(contenidoMultimedia);
        hechoDto.agregarContenidoMultimedia(contenidoMultimedia);
      });
    }

    hechoDto.setLatitud(hechoDtoSubir.getLatitud());
    hechoDto.setLongitud(hechoDtoSubir.getLongitud());

    if (hechoDtoSubir.getProvincia() != null) {
      hechoDto.setProvincia(hechoDtoSubir.getProvincia());
    }

    if (hechoDtoSubir.getLocalidad() != null) {
      hechoDto.setLocalidad(hechoDtoSubir.getLocalidad());
    }

    if (hechoDtoSubir.getCalle() != null) {
      hechoDto.setCalle(hechoDtoSubir.getCalle());
    }

    if (hechoDtoSubir.getAltura() != null) {
      hechoDto.setAltura(hechoDtoSubir.getAltura());
    }


    if (hechoDtoSubir.getFechaAcontecimiento() != null && !hechoDtoSubir.getFechaAcontecimiento().isBlank()) {
      // datetime-local suele venir como "2025-11-24T16:00" sin segundos
      try {
        String fechaStr = hechoDtoSubir.getFechaAcontecimiento();
        if (fechaStr.length() == 16) { // yyyy-MM-ddTHH:mm
          fechaStr = fechaStr + ":00"; // agregar segundos
        }
        hechoDto.setFechaAcontecimiento(LocalDateTime.parse(fechaStr));
      } catch (Exception e) {
        // si falla el parseo, lo dejamos null o podrías loguear
        hechoDto.setFechaAcontecimiento(null);
      }
    }

    if (hechoDtoSubir.getContribuyente() != null) {
      hechoDto.setContribuyente(hechoDtoSubir.getContribuyente());
    }

    return hechoDto;
  }

}
