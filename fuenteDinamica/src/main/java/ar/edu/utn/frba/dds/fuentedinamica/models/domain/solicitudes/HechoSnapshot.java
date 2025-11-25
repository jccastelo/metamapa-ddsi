package ar.edu.utn.frba.dds.fuentedinamica.models.domain.solicitudes;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Categoria;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Contribuyente;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Etiqueta;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.contenidoMultimedia.ContenidoMultimedia;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.origen.Origen;
import ar.edu.utn.frba.dds.fuentedinamica.models.domain.ubicacion.Ubicacion;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hechoSnapshot")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class HechoSnapshot {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "idHechoOriginal")
  private String idHechoOriginal;

  @Column(name = "titulo")
  private String titulo;

  @Column(nullable = true, name = "descripcion")
  private String descripcion;

  @Embedded
  private Categoria categoria;

  @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  @JoinColumn(name = "ubicacion_id")
  private Ubicacion ubicacion;

  @Column(nullable = false, name = "fechaAcontecimiento")
  private LocalDateTime fechaAcontecimiento;

  @Column(name = "fechaDeCarga", nullable = true)
  private LocalDateTime fechaDeCarga;

  @Enumerated(EnumType.STRING)
  @Column(name = "origen")
  private Origen origen;

  @Column(name = "estaEliminado")
  private Boolean estaEliminado;

  @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  @JoinTable(
      name = "hechoSnapshot_etiqueta",
      joinColumns = @JoinColumn(name = "hecho_id"),
      inverseJoinColumns = @JoinColumn(name = "etiqueta_id")
  )
  private List<Etiqueta> etiquetas;

  @OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE})
  @JoinColumn(name = "hecho_snap_id")
  private List<ContenidoMultimedia> contenidoMultimedia;

  @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  @JoinColumn(name = "contribuyente_id")
  private Contribuyente contribuyente;

  public void agregarMultimedia(ContenidoMultimedia contenido) {

    if (this.contenidoMultimedia == null) {
      this.contenidoMultimedia = new ArrayList<>();
    }
    this.contenidoMultimedia.add(contenido);
  }

}
