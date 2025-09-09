package ar.edu.utn.frba.dds.servicioestadisticas.models.repositories;

import ar.edu.utn.frba.dds.servicioestadisticas.models.domain.resultados.ResultadoCategoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IResultadoCategoriaRepository extends JpaRepository<ResultadoCategoria, String> {
}
