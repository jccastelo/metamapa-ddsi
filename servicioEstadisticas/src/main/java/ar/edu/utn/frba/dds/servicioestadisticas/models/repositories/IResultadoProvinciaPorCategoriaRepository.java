package ar.edu.utn.frba.dds.servicioestadisticas.models.repositories;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvinciaPorCategoria;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

@Hidden
public interface IResultadoProvinciaPorCategoriaRepository extends JpaRepository<ResultadoProvinciaPorCategoria, String> {

  List<ResultadoProvinciaPorCategoria> findResultadoProvinciaPorCategoriasByCategoriaAndTimestampBetween(String categoria, LocalDateTime inicio, LocalDateTime fin);

}
