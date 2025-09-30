package ar.edu.utn.frba.dds.servicioestadisticas.models.repositories;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvincia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface IResultadoProvinciaRepository extends JpaRepository<ResultadoProvincia, String> {

  List<ResultadoProvincia> findResultadoProvinciasByTimestampBetween(LocalDateTime fechaInicial, LocalDateTime fechaFinal);

}
