package ar.edu.utn.frba.dds.fuenteproxy.models.entities;




import ar.edu.utn.frba.dds.fuenteproxy.models.entities.origen.Origen;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.ubicacion.Ubicacion;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "hecho")
@NoArgsConstructor
@Getter
@Setter
public class Hecho {
  @Id @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(nullable = false, name = "titulo")
  private String titulo;
  @Transient
  private String descripcion;
  @Transient
  private Categoria categoria;
  @Transient
  private Ubicacion ubicacion;
  @Transient
  private LocalDateTime fechaAcontecimiento;
  @Transient
  private LocalDateTime fechaDeCarga;

  @Column(nullable = false, name = "eliminado")
  private Boolean estaEliminado;

  @Transient
  private List<Etiqueta> etiquetas;
  @Transient
  private Origen origen;
  @Transient
  private Contribuyente contribuyente;

  @Column(nullable = false, name = "id_externa")
  private String idExterna;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "proxy_id")
  private Proxy proxy;

  public Hecho(String titulo) {
    this.titulo = titulo;
    this.descripcion = "";
    this.ubicacion = null;
    this.fechaAcontecimiento = null;
    this.fechaDeCarga = LocalDateTime.now();
    this.origen = null;
    this.estaEliminado = false;
    this.contribuyente = null;
    this.etiquetas = new ArrayList<>();
  }

  public boolean contieneTexto(String texto) {
    return titulo.toLowerCase().contains(texto.toLowerCase())
        || descripcion.toLowerCase().contains(texto.toLowerCase());
  }

  public void agregarEtiqueta(Etiqueta etiqueta) {
    if (!this.etiquetas.contains(etiqueta)) {
      this.etiquetas.add(etiqueta);
    }
  }


  //Para un print
  @Override
  public String toString() {
    return "Hecho { \n\t"
        + "titulo = '" + titulo + "\n\t"
        + "ubicacion = " + ubicacion + "\n\t"
        + "fecha = " + fechaAcontecimiento + "\n\t"
        + "origen = " + origen + "\n\t"
        + "etiquetas = " + etiquetas + "\n}"
        + "}\n";
  }
}
