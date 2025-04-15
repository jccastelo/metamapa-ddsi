package domain;

import domain.criteriosPertenencia.CriterioDePertenencia;
import domain.filtrosDeBusqueda.Filtro;
import domain.fuentes.Fuente;

import java.util.List;

public class Coleccion {

    private String titulo;
    private String descripcion;
    private List<CriterioDePertenencia> criteriosDeDependencia;
    private List<Fuente> listaDeFuentes;
    private List<Hecho> listaDeHechos;
    private List<Hecho> filtrarPor(List<Filtro> listaDeFiltros){
        //TODO
        return null;
    }
}
