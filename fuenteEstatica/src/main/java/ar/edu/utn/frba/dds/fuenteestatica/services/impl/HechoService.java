package ar.edu.utn.frba.dds.fuenteestatica.services.impl;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Categoria;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Etiqueta;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteestatica.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuenteestatica.services.IHechoService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HechoService implements IHechoService {
  @Autowired
  private IHechoRepository hechoRepository;

  @Override
  public List<Hecho> obtenerHechosDeFuente(Fuente unaFuente)  {
    return unaFuente.importarHechos();
  }

  @Override
  public List<HechoOutputDTO> obtenerHechosAPartirDeArchivo(String nombrearchivo) {
    return this.hechosToDto(this.hechoRepository
        .findAll()
        .stream()
        .filter(hecho -> hecho.getArchivoOrigen()
            .getNombre()
            .equals(nombrearchivo))
        .collect(Collectors.toList()));
  }

  @Override
  public List<HechoOutputDTO> obtenerTodosLosHechos() {
    return this.hechosToDto(this.hechoRepository.findAll());
  }

  @Override
  public List<HechoOutputDTO> obtenerLosHechosDesde(LocalDateTime fecha) {
    return this.hechosToDto(this.hechoRepository
        .findAll()
        .stream()
        .filter(hecho -> hecho.getFechaDeCarga()
            .isAfter(fecha))
        .collect(Collectors.toList()));
  }

  @Override
  public HechoOutputDTO eliminarHecho(String hechoId, Boolean estaEliminado) {
    var hechoOpt = this.hechoRepository.findById(hechoId);

    Hecho hecho = hechoOpt.orElseThrow(() ->
        new RuntimeException("Hecho no encontrado con id: " + hechoId));

    hecho.setEstaEliminado(estaEliminado);
    this.hechoRepository.save(hecho);
    return this.hechoToDto(hecho);
  }

  private List<HechoOutputDTO> hechosToDto(List<Hecho> hechos) {
    return hechos.stream().map(this::hechoToDto).collect(Collectors.toList());
  }

  private HechoOutputDTO hechoToDto(Hecho hecho) {
    HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
    hechoOutputDTO.setId(hecho.getId());
    hechoOutputDTO.setTitulo(hecho.getTitulo());
    hechoOutputDTO.setDescripcion(hecho.getDescripcion());
    hechoOutputDTO.setCategoriasId(hecho.getCategorias().stream().map(Categoria::getId).collect(Collectors.toList()));
    hechoOutputDTO.setLatitud(hecho.getUbicacion().getLatitud());
    hechoOutputDTO.setLongitud(hecho.getUbicacion().getLongitud());
    hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
    hechoOutputDTO.setFechaDeCarga(hecho.getFechaDeCarga());
    hechoOutputDTO.setEtiquetasId(hecho.getEtiquetas().stream().map(Etiqueta::getId).collect(Collectors.toList()));
    hechoOutputDTO.setEstaEliminado(hecho.getEstaEliminado());
    hechoOutputDTO.setArchivoOrigen(hecho.getArchivoOrigen().getNombre());
    return hechoOutputDTO;
  }
}
