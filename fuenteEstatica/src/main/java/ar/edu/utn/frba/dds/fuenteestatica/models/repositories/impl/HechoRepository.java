//package ar.edu.utn.frba.dds.fuenteestatica.models.repositories.impl;
//
//import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;
//import ar.edu.utn.frba.dds.fuenteestatica.models.domain.fuentes.FuenteEstatica;
//import ar.edu.utn.frba.dds.fuenteestatica.models.repositories.IHechoRepository;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.UUID;
//import java.util.stream.Collectors;
//import org.springframework.stereotype.Repository;
//
//@Repository
//public class HechoRepository implements IHechoRepository {
//  private List<Hecho> listaDeHechos;
//
//  public HechoRepository() {
//    this.listaDeHechos = new ArrayList<>();
//  }
//
//  @Override
//  public Hecho save(Hecho hecho) {
//    if (hecho.getId() == null) {
//      hecho.setId(this.obtenerProximaId());
//      this.listaDeHechos.add(hecho);
//    } else {
//      this.listaDeHechos.remove(this.findById(hecho.getId()));
//      this.listaDeHechos.add(hecho);
//    }
//    return hecho;
//  }
//
//  @Override
//  public List<Hecho> findAll() {
//    return listaDeHechos;
//  }
//
//  @Override
//  public Hecho findById(String id) {
//    return this.listaDeHechos.stream().filter(h -> h.getId().equals(id)).findFirst().orElse(null);
//  }
//
//  @Override
//  public List<Hecho> filtrarPorArchivo(String nombreArchivo) {
//    return listaDeHechos.stream().filter(hecho -> hecho.getArchivoOrigen().getNombre().equals(nombreArchivo)).collect(Collectors.toList());
//  }
//
//  @Override
//  public List<Hecho> findDesdeFecha(LocalDateTime fecha) {
//    return listaDeHechos.stream().filter(hecho -> hecho.getFechaDeCarga().isAfter(fecha)).collect(Collectors.toList());
//  }
//
//  private String obtenerProximaId() {
//    return UUID.randomUUID().toString().replace("-", "");
//  }
//}
