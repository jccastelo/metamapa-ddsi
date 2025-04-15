package domain.fuentes;

import domain.Hecho;
import domain.fuentes.estrategiasFuenteEstatica.EstrategiaImportacionEstatica;

import java.util.List;

public class FuenteEstatica implements Fuente{

    private String pathArchivos;
    private EstrategiaImportacionEstatica estartegiaDeImportacion;
    @Override
    public List<Hecho> importarHechos() {
        //TODO fijarse como aplicar alguna forma de usar la estrategiaCSV con lo q vimos en la clase 15/04 o descartar
        return null;
    }

}
