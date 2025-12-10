package ar.edu.utn.frba.dds.fuenteestatica.models.repositories.specs;

import ar.edu.utn.frba.dds.fuenteestatica.models.domain.Hecho;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class HechoSpecifications {

  /**
   * Filtra por nombre exacto de la categoría asociada al Hecho.
   * Asume un campo "categoria" en Hecho con propiedad "nombre".
   */
  public static Specification<Hecho> categoriaNombreEquals(String nombre) {
    if (nombre == null || nombre.isBlank()) return null;
    return (root, query, cb) -> cb.equal(root.get("categoria").get("nombre"), nombre);
    // Si Categoria es @ManyToOne y requiere join:
    // return (root, query, cb) -> cb.equal(root.join("categoria").get("nombre"), nombre);
  }

  /**
   * Filtra por fecha de acontecimiento dentro de un rango.
   * Si solo se pasa desde/hasta, aplica el operador correspondiente.
   */
  public static Specification<Hecho> fechaAcontecimientoBetween(LocalDateTime desde, LocalDateTime hasta) {
    if (desde == null && hasta == null) return null;
    if (desde != null && hasta != null) {
      return (root, query, cb) -> cb.between(root.get("fechaAcontecimiento"), desde, hasta);
    } else if (desde != null) {
      return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("fechaAcontecimiento"), desde);
    } else {
      return (root, query, cb) -> cb.lessThanOrEqualTo(root.get("fechaAcontecimiento"), hasta);
    }
  }

  /**
   * Filtra por provincia dentro de la ubicacion del Hecho.
   * Si Ubicacion es @Embedded, usar root.get("ubicacion").get("provincia").
   * Si es entidad relacionada, cambiar a join("ubicacion").get("provincia").
   */
  public static Specification<Hecho> provinciaEquals(String provincia) {
    if (provincia == null || provincia.isBlank()) return null;
    return (root, query, cb) -> cb.equal(root.get("ubicacion").get("provincia"), provincia);
  }

  /**
   * Filtra por localidad dentro de la ubicacion del Hecho.
   */
  public static Specification<Hecho> localidadEquals(String localidad) {
    if (localidad == null || localidad.isBlank()) return null;
    return (root, query, cb) -> cb.equal(root.get("ubicacion").get("localidad"), localidad);
  }

  /**
   * Filtra por el id del archivo de origen asociado al Hecho.
   */
  public static Specification<Hecho> archivoOrigenIdEquals(String archivoId) {
    if (archivoId == null || archivoId.isBlank()) return null;
    return (root, query, cb) -> cb.equal(root.get("archivoOrigen").get("id"), archivoId);
    // Si Archivo es entidad relacionada y requiere join:
    // return (root, query, cb) -> cb.equal(root.join("archivoOrigen").get("id"), archivoId);
  }
}
