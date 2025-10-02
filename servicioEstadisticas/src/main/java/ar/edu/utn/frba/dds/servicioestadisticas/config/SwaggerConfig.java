package ar.edu.utn.frba.dds.servicioestadisticas.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

  @Bean
  public GroupedOpenApi estadisticasApi() {
    return GroupedOpenApi.builder()
        .group("Estadisticas")
        .packagesToScan("ar.edu.utn.frba.dds.servicioestadisticas.controllers")
        .build();
  }
}
