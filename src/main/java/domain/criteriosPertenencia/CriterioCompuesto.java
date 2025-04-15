package domain.criteriosPertenencia;

import domain.Hecho;

import java.util.List;

public class CriterioCompuesto implements CriterioDePertenencia{

    private List<CriterioDePertenencia> listaDeCriterios;
    @Override
    public Boolean cumpleCriterio(Hecho unHecho) {
        return null;
    }
}
