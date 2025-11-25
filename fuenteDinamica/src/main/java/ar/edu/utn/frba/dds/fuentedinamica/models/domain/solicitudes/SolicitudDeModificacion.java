package ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Administrador;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.origen.Origen;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "solicitudModificacion")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class SolicitudDeModificacion {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE,  CascadeType.PERSIST})
  @JoinColumn(name = "contribuyente_id")
  private Contribuyente solicitante;

  @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.MERGE)
  @JoinColumn(name = "hecho_id")
  private Hecho hechoARevisar;

  @OneToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private HechoSnapshot hechoModificado;

  @Column(name = "fechaDeAlta")
  private LocalDateTime fechaDeAlta;

  @OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  @JoinColumn(name = "solicitudModificacion_id")
  @OrderBy("fechaDeRevision ASC")
  private List<EstadoRevision> estadosRevision;

  //private List<HechoSnapshot> historialModificados;


  public SolicitudDeModificacion(Contribuyente solicitante, Hecho hechoARevisar, HechoSnapshot hechoModificado) {
    this.solicitante = solicitante;
    this.hechoARevisar = hechoARevisar;
    this.hechoModificado = hechoModificado;
    this.estadosRevision = new ArrayList<>();
    this.estadosRevision.add(new EstadoRevision());
    this.fechaDeAlta = LocalDateTime.now();
  }

  public void aceptarRevision(LocalDateTime fechaDeRevision, Administrador administrador) {
    //this.historialModificados.add(this.hechoASnapshot(this.hechoARevisar));
    var id = this.hechoARevisar.getId();
    var fechaCarga = this.hechoARevisar.getFechaDeCarga();
    this.hechoARevisar = snapshotAHecho(this.hechoModificado);
    this.hechoARevisar.setId(id);
    this.hechoARevisar.setFechaDeCarga(fechaCarga);
    this.estadosRevision.add(new EstadoRevision(PosibleEstado.CONFIRMADA, administrador, fechaDeRevision));
  }

  public void aceptarConSugerencia(LocalDateTime fechaDeRevision, Administrador administrador, String comentario) {
    //this.historialModificados.add(this.hechoASnapshot(this.hechoARevisar));
    var id = this.hechoARevisar.getId();
    var fechaCarga = this.hechoARevisar.getFechaDeCarga();
    this.hechoARevisar = snapshotAHecho(this.hechoModificado);
    this.hechoARevisar.setId(id);
    this.hechoARevisar.setFechaDeCarga(fechaCarga);
    this.estadosRevision.add(new EstadoRevision(PosibleEstado.CONFIRMADA_SUGERENCIA, administrador, fechaDeRevision, comentario));
  }

  public void rechazarRevision(LocalDateTime fechaDeRevision, Administrador administrador) {
    this.estadosRevision.add(new EstadoRevision(PosibleEstado.RECHAZADA, administrador, fechaDeRevision));
  }

  public PosibleEstado getEstadoRevisionActual() {
    return this.estadosRevision.get(this.estadosRevision.size() - 1).getEstadoRevision();
  }

  public LocalDateTime getFechaUltimaRevision() {
    if (this.estadosRevision.size() == 1) {
      throw new RuntimeException("Esta solicitud no tiene fechas de revisión aún.");
    }
    return this.getUltimoEstadoRevision().getFechaDeRevision();
  }

  public EstadoRevision getUltimoEstadoRevision() {
    return this.estadosRevision.get(this.estadosRevision.size() - 1);
  }

  private Hecho snapshotAHecho(HechoSnapshot hecho) {
    Hecho copia = new Hecho();
    copia.setId(hecho.getIdHechoOriginal());
    copia.setTitulo(hecho.getTitulo());
    copia.setDescripcion(hecho.getDescripcion());
    copia.setCategoria(hecho.getCategoria());
    copia.setContenidoMultimedia(hecho.getContenidoMultimedia());
    copia.setUbicacion(hecho.getUbicacion());
    copia.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
    copia.setOrigen(Origen.CONTRIBUYENTE);
    copia.setContribuyente(hecho.getContribuyente());
    copia.setEtiquetas(hecho.getEtiquetas());
    return copia;
  }

  private HechoSnapshot hechoASnapshot(Hecho hecho) {
    HechoSnapshot copia = new HechoSnapshot();
    copia.setIdHechoOriginal(hecho.getId());
    copia.setTitulo(hecho.getTitulo());
    copia.setDescripcion(hecho.getDescripcion());
    copia.setCategoria(hecho.getCategoria());
    copia.setContenidoMultimedia(hecho.getContenidoMultimedia());
    copia.setUbicacion(hecho.getUbicacion());
    copia.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
    copia.setFechaDeCarga(hecho.getFechaDeCarga());
    copia.setOrigen(hecho.getOrigen());
    copia.setEstaEliminado(hecho.getEstaEliminado());
    copia.setContribuyente(hecho.getContribuyente());
    copia.setEtiquetas(hecho.getEtiquetas());
    return copia;
  }
}
