package ar.edu.utn.frba.dds.servicioestadisticas.models.repositories;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvinciaPorCategoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IResultadoProvinciaPorCategoriaRepository extends JpaRepository<ResultadoProvinciaPorCategoria, String> {
}
