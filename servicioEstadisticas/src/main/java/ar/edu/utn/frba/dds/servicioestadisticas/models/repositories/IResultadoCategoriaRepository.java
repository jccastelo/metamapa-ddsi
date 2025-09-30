package ar.edu.utn.frba.dds.servicioestadisticas.models.repositories;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoCategoria;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

@Hidden
public interface IResultadoCategoriaRepository extends JpaRepository<ResultadoCategoria, String> {

  List<ResultadoCategoria> findResultadoCategoriasByTimestampBetween(LocalDateTime fechaInicial, LocalDateTime fechaFinal);

}
