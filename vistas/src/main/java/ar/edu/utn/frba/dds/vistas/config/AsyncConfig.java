package ar.edu.utn.frba.dds.vistas.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskDecorator;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

@Configuration
public class AsyncConfig {

  @Bean(name = "taskExecutor")
  public ThreadPoolTaskExecutor threadPoolTaskExecutor() {
    ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
    executor.setCorePoolSize(5);
    executor.setMaxPoolSize(20);
    executor.setQueueCapacity(100);
    executor.setThreadNamePrefix("vistas-async-");
    executor.setTaskDecorator(new ContextCopyingTaskDecorator());
    executor.initialize();
    return executor;
  }

  /**
   * Copia RequestAttributes (y SecurityContext) de la hebra que inicia la tarea
   * a la hebra que ejecuta la tarea asíncrona.
   */
  public static class ContextCopyingTaskDecorator implements TaskDecorator {
    @Override
    public Runnable decorate(Runnable runnable) {
      RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
      SecurityContext securityContext = SecurityContextHolder.getContext();

      return () -> {
        try {
          if (requestAttributes != null) {
            RequestContextHolder.setRequestAttributes(requestAttributes);
          }
          if (securityContext != null) {
            SecurityContextHolder.setContext(securityContext);
          }
          runnable.run();
        } finally {
          RequestContextHolder.resetRequestAttributes();
          SecurityContextHolder.clearContext();
        }
      };
    }
  }
}

