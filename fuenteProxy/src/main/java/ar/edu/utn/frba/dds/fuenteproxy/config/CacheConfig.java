package ar.edu.utn.frba.dds.fuenteproxy.config;
import java.util.concurrent.TimeUnit;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import com.github.benmanes.caffeine.cache.Caffeine;
@Configuration
public class CacheConfig {
    @Bean
    public Caffeine<Object, Object> caffeineConfig() {
      return Caffeine.newBuilder()
          .expireAfterWrite(24, TimeUnit.HOURS);
    }
    @Bean
    public CacheManager cacheManager(Caffeine<Object, Object> caffeine) {
      CaffeineCacheManager cacheManager = new CaffeineCacheManager("hechosDesastres");
      cacheManager.setCaffeine(caffeine);
      return cacheManager;
    }
}
