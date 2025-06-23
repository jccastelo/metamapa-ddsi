package ar.edu.utn.frba.dds.fuenteproxy;

import ar.edu.utn.frba.dds.fuenteproxy.models.dtos.output.HechoOutputDTO;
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

@SpringBootTest
class FuenteProxyApplicationTests {

  @Test
  void contextLoads() {
  }
  @Test
  @DisplayName("Test para ver si funciona el mock de una instancia de Metamapa")
  void traerHechosDeMetamapa(){

    EstrategiaImportacionProxy estrategiaMetamapa = new EstrategiaMetamapa();
    Fuente fuenteMetamapa = new FuenteProxy(estrategiaMetamapa,"https://1906810b-764c-44e4-a887-b1daa0d7c9db.mock.pstmn.io");
    for(HechoOutputDTO hecho : estrategiaMetamapa.obtenerHechosDeFuente(fuenteMetamapa.getDireccionDeLaFuente())){
      System.out.printf("%d\n", hecho.getId());
    }
  }

  @Test
  void traerHechosDeDesastres(){
    EstrategiaDesastresNaturales miEstrategia = new EstrategiaDesastresNaturales();
    ITipoToken bearer = new Bearer();
    Authorization autorizacion = new Authorization(bearer, "rY3j0CD1b4hpJBNWwZvJkva2NhsGEukeS2pFQkjE2yMBmk6sdlGQ5ATQkpYo");
    miEstrategia.setAccessToken(autorizacion);

    Fuente fuenteDesastres = new FuenteProxy(miEstrategia,"https://api-ddsi.disilab.ar/public");
    for(HechoOutputDTO hecho : miEstrategia.obtenerHechosDeFuente(fuenteDesastres.getDireccionDeLaFuente())){
      System.out.printf("%d\n", hecho.getId());
    }
  }
}
