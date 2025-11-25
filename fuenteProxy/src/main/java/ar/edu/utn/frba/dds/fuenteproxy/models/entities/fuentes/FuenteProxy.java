package ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes;

import ar.edu.utn.frba.dds.fuenteproxy.converters.EstrategiaFuenteProxyAttributeConverter;
import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Hecho;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Entity
@Table(name = "fuenteProxy")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class FuenteProxy implements Fuente {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @OneToOne(cascade = CascadeType.ALL)
  @JoinColumn(name = "proxy_id")
  private Proxy proxy;

  @Column(name = "fuenteProxy_url")
  private String direccionDelaFuente;

  @Column(name = "fuenteProxy_tipo")
  @Convert(converter = EstrategiaFuenteProxyAttributeConverter.class)
  private EstrategiaImportacionProxy servicioDeImportacion;

  public FuenteProxy(Proxy proxy, EstrategiaImportacionProxy unaEstrategia, String url) {
    this.proxy = proxy;
    this.servicioDeImportacion = unaEstrategia;
    this.direccionDelaFuente = url;
  }

  @Override
  public List<HechoOutputDTO> importarHechos() {
    return servicioDeImportacion.obtenerHechosDeFuente(this.direccionDelaFuente, this.proxy);
  }

  @Override
  public HechoOutputDTO traerHechoParticular(String id) {
    return servicioDeImportacion.obtenerHechoParticular(this.direccionDelaFuente,id);
  }


  @Override
  public EstrategiaImportacionProxy getEstrategia() {
    return this.servicioDeImportacion;
  }

  @Override
  public String getDireccionDeLaFuente() {
    return this.direccionDelaFuente;
  }
}
