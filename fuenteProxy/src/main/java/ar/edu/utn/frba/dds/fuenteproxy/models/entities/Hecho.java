package ar.edu.utn.frba.dds.fuenteproxy.models.entities;




import ar.edu.utn.frba.dds.fuenteproxy.models.entities.origen.Origen;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.ubicacion.Coordenadas;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.ubicacion.Ubicacion;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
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
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(nullable = false, name = "titulo")
  private String titulo;

  @Column(name = "descripcion", columnDefinition = "text")
  private String descripcion;

  @Column(name = "categoria")
  private String categoria;

  @ManyToOne(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  @JoinColumn(name = "ubicacion_id")
  private Ubicacion ubicacion;

  @Column(name = "fechaAcontecimiento")
  private LocalDateTime fechaAcontecimiento;

  @Column(name = "fechaDeCarga")
  private LocalDateTime fechaDeCarga;

  @Column(name = "estaEliminado")
  private Boolean estaEliminado;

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
    this.estaEliminado = false;
  }

  public boolean contieneTexto(String texto) {
    return titulo.toLowerCase().contains(texto.toLowerCase())
        || descripcion.toLowerCase().contains(texto.toLowerCase());
  }


  //Para un print
  @Override
  public String toString() {
    return "Hecho { \n\t"
        + "titulo = '" + titulo + "\n\t"
        + "ubicacion = " + ubicacion + "\n\t"
        + "fecha = " + fechaAcontecimiento + "\n\t"
        + "}\n";
  }
}
