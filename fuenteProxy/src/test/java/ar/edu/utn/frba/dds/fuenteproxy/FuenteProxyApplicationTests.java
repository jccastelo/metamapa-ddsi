package ar.edu.utn.frba.dds.fuenteproxy;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.Proxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.Fuente;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.FuenteProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.EstrategiaImportacionProxy;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaDesastresNaturales;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.EstrategiaMetamapa;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.headers.Authorization;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.headers.authorization.Bearer;
import ar.edu.utn.frba.dds.fuenteproxy.models.entities.fuentes.estrategiasFuenteProxy.impl.headers.authorization.ITipoToken;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.reactive.function.client.WebClient;

import static org.mockito.Mockito.mock;

@SpringBootTest
class FuenteProxyApplicationTests {

  @Test
  void contextLoads() {
  }
  @Test
  @DisplayName("Test para ver si funciona el mock de una instancia de Metamapa")
  void traerHechosDeMetamapa(){
    WebClient webCLientPrueba = WebClient.builder().baseUrl("https://1906810b-764c-44e4-a887-b1daa0d7c9db.mock.pstmn.io").build();

    EstrategiaImportacionProxy estrategiaMetamapa = new EstrategiaMetamapa(webCLientPrueba);

    Fuente fuenteMetamapa = new FuenteProxy(new Proxy("Metamapa"), estrategiaMetamapa,"https://1906810b-764c-44e4-a887-b1daa0d7c9db.mock.pstmn.io");

    for(HechoOutputDTO hecho : fuenteMetamapa.importarHechos()){
      System.out.printf("%s\n", hecho.getId());
    }
  }

  @Test
  void traerHechosDeDesastres(){
    WebClient webClient = WebClient.builder().build();

    EstrategiaDesastresNaturales miEstrategia = new EstrategiaDesastresNaturales(webClient);

    Fuente fuenteDesastres = new FuenteProxy(new Proxy("api-desastres"), miEstrategia,"https://api-ddsi.disilab.ar/public");

    for(HechoOutputDTO hecho : fuenteDesastres.importarHechos()){
      System.out.printf("%s\n", hecho.getId());
    }
  }

  @Test
  void traerHechosDesastresConMock(){
    /*
    WebClient webClientMock = mock(WebClient.class);
    /*ITipoToken bearer = new Bearer();
    Authorization autorizacion = new Authorization( bearer, "Aca pegar la clave");
    miEstrategia.setAccessToken(autorizacion);

    Fuente fuenteDesastres = new FuenteProxy(miEstrategia,"");
    for(HechoOutputDTO hecho : fuenteDesastres.importarHechos()){
      System.out.printf("%d\n", hecho.getId());
    }*/
  }

  @Test
  void armadoDeRutaWeb(){
    //EstrategiaDesastresNaturales miEstrategia = new EstrategiaDesastresNaturales(webClient);
  }
}
