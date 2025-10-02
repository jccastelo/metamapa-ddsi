package ar.edu.utn.frba.dds.servicioestadisticas.models.repositories;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoCategoria;
import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoSpam;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

@Hidden
public interface IResultadoSpamRepository extends JpaRepository<ResultadoSpam, String> {

  List<ResultadoSpam> findResultadoSpamsByTimestampBetween(LocalDateTime inicio, LocalDateTime fin);

}
