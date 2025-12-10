package ar.edu.utn.frba.dds.fuenteestatica.services.impl;

import static org.springframework.data.jpa.domain.Specification.where;
import static ar.edu.utn.frba.dds.fuenteestatica.models.repositories.specs.HechoSpecifications.*;


import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Categoria;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Etiqueta;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.ArchivoDto;
import ar.edu.utn.frba.dds.fuenteestatica.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteestatica.models.repositories.IHechoRepository;
import ar.edu.utn.frba.dds.fuenteestatica.services.IHechoService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import ar.edu.utn.frba.dds.fuenteestatica.services.georef.ConversorCoordenadas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HechoService implements IHechoService {
  @Autowired
  private IHechoRepository hechoRepository;

  @Autowired
  private ConversorCoordenadas conversorCoordenadas;

  @Override
  public List<Hecho> obtenerHechosDeFuente(Fuente unaFuente)  {
    return unaFuente.importarHechos();
  }

  @Override
  public List<HechoOutputDTO> obtenerHechosAPartirDeArchivo(String idArchivo) {
    return this.hechosToDto(this.hechoRepository.findHechosByArchivoOrigen_Id(idArchivo));
  }

  @Override
  public List<HechoOutputDTO> buscarHechosPorArchivoYFiltros(String archivoId,
                                                    String categoriaNombre,
                                                    LocalDateTime fechaDesde,
                                                    LocalDateTime fechaHasta,
                                                    String provincia,
                                                    String localidad) {
    var spec = where(archivoOrigenIdEquals(archivoId))
        .and(categoriaNombreEquals(categoriaNombre))
        .and(fechaAcontecimientoBetween(fechaDesde, fechaHasta))
        .and(provinciaEquals(provincia))
        .and(localidadEquals(localidad));

    return hechoRepository.findAll(spec).stream().map(this::hechoToDto).collect(Collectors.toList());
  }

  @Override
  public List<HechoOutputDTO> obtenerTodosLosHechos() {
    return this.hechosToDto(this.hechoRepository.findAll());
  }

  @Override
  public List<HechoOutputDTO> obtenerLosHechosDesde(LocalDateTime fecha) {
    return this.hechosToDto(this.hechoRepository
        .findHechosByFechaDeCargaAfter(fecha));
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

  // COMPLETAR UBICACIONES CADA CIERTAS HS
  @Override
  @Transactional
  public void completarUbicaciones() {

    List<Hecho> hechosSinProvincia = this.hechoRepository.findHechosByUbicacion_ProvinciaIsNull();

    try {
      this.conversorCoordenadas.setearProvincias(hechosSinProvincia);
    } catch (Exception e) {
      throw new RuntimeException("Error al setear provincias desde Georef", e);
    }

    this.hechoRepository.saveAll(hechosSinProvincia);
  }

  private List<HechoOutputDTO> hechosToDto(List<Hecho> hechos) {
    return hechos.stream().map(this::hechoToDto).collect(Collectors.toList());
  }

  private HechoOutputDTO hechoToDto(Hecho hecho) {
    HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
    hechoOutputDTO.setId(hecho.getId());
    hechoOutputDTO.setTitulo(hecho.getTitulo());
    hechoOutputDTO.setDescripcion(hecho.getDescripcion());
    hechoOutputDTO.setCategoria(hecho.getCategoria().getNombre());
    hechoOutputDTO.setLatitud(hecho.getUbicacion().getLatitud());
    hechoOutputDTO.setLongitud(hecho.getUbicacion().getLongitud());

    if (hecho.getUbicacion().getProvincia() != null) {
      hechoOutputDTO.setProvincia(hecho.getUbicacion().getProvincia());
    }

    if (hecho.getUbicacion().getLocalidad() != null) {
      hechoOutputDTO.setLocalidad(hecho.getUbicacion().getLocalidad());
    }

    hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
    hechoOutputDTO.setFechaDeCarga(hecho.getFechaDeCarga());
    hechoOutputDTO.setOrigen(this.origenToDto(hecho.getOrigen()));
    hechoOutputDTO.setEtiquetasId(hecho.getEtiquetas().stream().map(Etiqueta::getId).collect(Collectors.toList()));
    hechoOutputDTO.setEstaEliminado(hecho.getEstaEliminado());
    var archivoDto = new ArchivoDto();
    archivoDto.setId(hecho.getArchivoOrigen().getId());
    archivoDto.setNombre(hecho.getArchivoOrigen().getNombre());
    hechoOutputDTO.setArchivoOrigen(archivoDto);
    return hechoOutputDTO;
  }

  private String origenToDto(Origen origen) {
    return switch (origen) {
      case DATASET -> "DATASET";
      case MANUAL -> "MANUAL";
      case CONTRIBUYENTE ->  "CONTRIBUYENTE";
      default -> null;
    };
  }
}
