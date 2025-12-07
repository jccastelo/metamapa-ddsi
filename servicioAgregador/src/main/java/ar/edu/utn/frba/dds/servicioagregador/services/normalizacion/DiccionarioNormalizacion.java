package ar.edu.utn.frba.dds.servicioagregador.services.normalizacion;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Component
public class DiccionarioNormalizacion {

  private final Map<String, Map<String, String>> diccionarios = new HashMap<>();

  @PostConstruct
  public void init() {
    cargarDiccionario("categorias");
    cargarDiccionario("provincias");
    cargarDiccionario("localidades");
    cargarDiccionario("paises");

    System.out.println(diccionarios);

  }

  private void cargarDiccionario(String nombre) {
    try (InputStream in = getClass().getResourceAsStream("/normalizacion/" + nombre + ".txt");
         BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {

      Map<String, String> map = new HashMap<>();
      String line;
      while ((line = reader.readLine()) != null) {
        line = line.trim();
        if (line.isEmpty() || line.startsWith("#")) continue;
        String[] partes = line.split("=", 2);
        if (partes.length < 2) continue;
        String key = partes[0].trim().toLowerCase();
        String value = partes[1].trim();
        map.put(key, value);
      }
      diccionarios.put(nombre, map);
    } catch (IOException e) {
      throw new RuntimeException("Error cargando diccionario: " + nombre, e);
    }
  }

  public String normalizar(String tipo, String valor) {

    if (valor == null) {
      return null;
    }

    String clave = valor.trim().toLowerCase();

    System.out.printf("NORMALIZACION, %s",clave);

    return diccionarios.getOrDefault(tipo, Map.of()).getOrDefault(clave, valor.trim());
  }
}
