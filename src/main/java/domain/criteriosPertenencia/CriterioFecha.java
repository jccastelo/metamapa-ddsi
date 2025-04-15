package domain.criteriosPertenencia;

import domain.Hecho;

import java.time.LocalDateTime;

public class CriterioFecha implements CriterioDePertenencia{

    private LocalDateTime fechaInicial;
    private LocalDateTime fechaFinal;
    @Override
    public Boolean cumpleCriterio(Hecho unHecho) {
        return null;
    }
}
