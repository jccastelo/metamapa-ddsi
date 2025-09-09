package ar.edu.utn.frba.dds.servicioestadisticas.models.repositories;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoProvincia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IResultadoProvinciaRepository extends JpaRepository<ResultadoProvincia, String> {
}
