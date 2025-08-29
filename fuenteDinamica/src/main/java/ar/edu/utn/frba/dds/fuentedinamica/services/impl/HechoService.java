package ar.edu.utn.frba.dds.fuentedinamica.services.impl;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Categoria;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Etiqueta;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.ubicacion.Ubicacion;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContenidoMultimediaDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.ContribuyenteDto;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.input.HechoInputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuentedinamica.models.repositories.impl.HechoRepository;
import ar.edu.utn.frba.dds.fuentedinamica.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HechoService implements IHechoService {

  private final IHechoRepository hechoRepository;

  public HechoService(HechoRepository hechosRepository) {
    this.hechoRepository = hechosRepository;
  }

  @Override
  public List<HechoOutputDTO> obtenerTodosLosHechos() {
    return this.hechosToDto(this.hechoRepository.findAll());
  }

  @Override
  public List<HechoOutputDTO> obtenerLosHechosDesde(LocalDateTime fecha) {
    return this.hechosToDto(this.hechoRepository.findDesdeFecha(fecha));
  }

  @Override
  public HechoOutputDTO obtenerPorId(String id) {
    return this.hechoToDto(this.hechoRepository.findById(id));
  }

  @Override
  public HechoOutputDTO eliminarHecho(String hechoId, Boolean estaEliminado) {
    var hecho = this.hechoRepository.findById(hechoId);
    hecho.setEstaEliminado(estaEliminado);
    this.hechoRepository.save(hecho);
    return this.hechoToDto(hecho);
  }

  @Override
  public HechoOutputDTO crearHecho(HechoInputDTO hechoInputDTO) {
    var hecho = new Hecho();
    hecho.setTitulo(hechoInputDTO.getTitulo());
    hecho.setDescripcion(hechoInputDTO.getDescripcion());
//    hechoInputDTO.getCategoriasId().forEach(categoriaId -> {
//      var cat = this.categoriaRepository.findById(categoriaId);
//      hecho.agregarCategoria(cat);
//    }) TODO con la persistencia
    hecho.setUbicacion(new Ubicacion(new Coordenadas(hechoInputDTO.getLatitud(), hechoInputDTO.getLongitud())));
    hecho.setFechaAcontecimiento(hechoInputDTO.getFechaAcontecimiento());
    var contribuyenteDto = hechoInputDTO.getContribuyente();
    hecho.setContribuyente(new Contribuyente(contribuyenteDto.getNombre(), contribuyenteDto.getApellido(), contribuyenteDto.getFechaDeNacimiento(), contribuyenteDto.getEstaRegistrado()));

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
    hechoOutputDTO.setEtiquetasId(hecho.getEtiquetas().stream().map(Etiqueta::getId).collect(Collectors.toList()));
    hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
    hechoOutputDTO.setFechaDeCarga(hecho.getFechaDeCarga());
    var contenidoMultimedia = hecho.getContenidoMultimedia();
    if (contenidoMultimedia != null) {
      hechoOutputDTO.setContenidoMultimedia(new ContenidoMultimediaDto(contenidoMultimedia.getPath(), contenidoMultimedia.getDescripcion()));
    }
    hechoOutputDTO.setOrigen(hecho.getOrigen().name());
    hechoOutputDTO.setLatitud(hecho.getUbicacion().getCoordenadas().getLatitud());
    hechoOutputDTO.setLongitud(hecho.getUbicacion().getCoordenadas().getLongitud());
    var contribuyente = hecho.getContribuyente();
    hechoOutputDTO.setContribuyente(new ContribuyenteDto(contribuyente.getNombre(), contribuyente.getApellido(), contribuyente.getFechaNacimiento(), contribuyente.getEstaRegistrado()));
    hechoOutputDTO.setEstaEliminado(hecho.getEstaEliminado());
    return hechoOutputDTO;
  }
}
