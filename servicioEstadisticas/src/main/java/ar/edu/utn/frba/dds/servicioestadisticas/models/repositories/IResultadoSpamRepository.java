package ar.edu.utn.frba.dds.servicioestadisticas.models.repositories;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoSpam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IResultadoSpamRepository extends JpaRepository<ResultadoSpam, String> {
}
