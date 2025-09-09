package ar.edu.utn.frba.dds.servicioestadisticas.models.repositories;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoHoraPorCategoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IResultadoHoraPorCategoriaRepository extends JpaRepository<ResultadoHoraPorCategoria, String> {
}
