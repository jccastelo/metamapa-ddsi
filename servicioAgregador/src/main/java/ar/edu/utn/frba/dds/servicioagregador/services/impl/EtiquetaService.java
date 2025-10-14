package ar.edu.utn.frba.dds.servicioagregador.services.impl;

import ar.edu.utn.frba.dds.servicioagregador.models.domain.Etiqueta;
import ar.edu.utn.frba.dds.servicioagregador.models.dtos.input.EtiquetaInputDto;
import ar.edu.utn.frba.dds.servicioagregador.models.repositories.IEtiquetaRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;

public class EtiquetaService {
  @Autowired
  private IEtiquetaRepository etiquetaRepository;

  public List<EtiquetaInputDto> getEtiquetas(){
    return etiquetaRepository.findAll()
        .stream()
        .map(this::etiquetaToInputDto)
        .collect(Collectors.toList());
  }

  private EtiquetaInputDto etiquetaToInputDto(Etiqueta etiqueta){
    EtiquetaInputDto etiquetaDto = new EtiquetaInputDto();
    etiquetaDto.setId(etiqueta.getId());
    etiquetaDto.setTitulo(etiqueta.getTitulo());
    return etiquetaDto;
  }
}
