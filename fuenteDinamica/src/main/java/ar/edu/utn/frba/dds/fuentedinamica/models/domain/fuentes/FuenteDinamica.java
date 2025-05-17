package ar.edu.utn.frba.dds.fuentedinamica.models.domain.fuentes;

import ar.edu.utn.frba.dds.fuentedinamica.models.domain.Hecho;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter@Setter
@AllArgsConstructor
public class FuenteDinamica implements Fuente {
  private List<Hecho> hechos;
  private Long id;

  public FuenteDinamica() {}
  @Override
  public List<Hecho> importarHechos() {
    return null; //TODO
  }

  public void agregarHecho(Hecho hecho) {
    this.hechos.add(hecho);
  }

  public void modificarHecho(Hecho hecho) {
    //TODO
  }

  @Override
  public String toString() {
    return "Dinamica";
  }

}


package domain.fuentes.dinamicas;

package domain.fuentes;

import domain.Hecho;
import domain.Administrador;
import domain.fuentes.Fuente;
import domain.fuentes.dinamicas.HechoDinamico;
import domain.fuentes.dinamicas.PosibleEstadoRevision;
import domain.fuentes.dinamicas.RepositorioHechosDinamicos;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import lombok.Getter;
import lombok.Setter;

/**
 * Implementación de una fuente dinámica que permite a los contribuyentes
 * subir hechos de forma anónima o registrada.
 */
@Getter
@Setter
public class FuenteDinamica implements Fuente {
    private String nombreFuente;
    private LocalDateTime fechaUltimaActualizacion;
    private RepositorioHechosDinamicos repositorio;

    public FuenteDinamica(String nombreFuente) {
        this.nombreFuente = nombreFuente;
        this.fechaUltimaActualizacion = LocalDateTime.now();
        this.repositorio = new RepositorioHechosDinamicos();
    }

    /**
     * Agrega un nuevo hecho dinámico al repositorio.
     * @param hechoDinamico El hecho dinámico a agregar
     */
    public void agregarHechoDinamico(HechoDinamico hechoDinamico) {
        repositorio.guardar(hechoDinamico);
        this.fechaUltimaActualizacion = LocalDateTime.now();
    }

    /**
     * Importa todos los hechos que hayan sido aceptados en la revisión.
     * @return Lista de hechos aceptados
     */
    @Override
    public List<Hecho> importarHechos() {
        return repositorio.listarPorEstado(PosibleEstadoRevision.ACEPTADO)
                .stream()
                .map(HechoDinamico::getHecho)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene los hechos pendientes de revisión para que los administradores
     * puedan revisarlos.
     * @return Lista de hechos pendientes de revisión
     */
    public List<HechoDinamico> getHechosPendientes() {
        return repositorio.listarPorEstado(PosibleEstadoRevision.PENDIENTE);
    }

    /**
     * Obtiene los hechos según su estado de revisión.
     * @param estado El estado de revisión a filtrar
     * @return Lista de hechos con el estado especificado
     */
    public List<HechoDinamico> getHechosPorEstado(PosibleEstadoRevision estado) {
        return repositorio.listarPorEstado(estado);
    }

    /**
     * Procesa la revisión de un hecho, aceptándolo.
     * @param idHecho ID del hecho a aceptar
     * @param administrador Administrador que realiza la revisión
     */
    public void aceptarHecho(String idHecho, Administrador administrador) {
        repositorio.buscarPorId(idHecho).ifPresent(hecho -> hecho.aceptar(administrador));
    }

    /**
     * Procesa la revisión de un hecho, aceptándolo con sugerencias.
     * @param idHecho ID del hecho a aceptar con sugerencias
     * @param administrador Administrador que realiza la revisión
     * @param sugerencias Sugerencias para el contribuyente
     */
    public void aceptarHechoConSugerencias(String idHecho, Administrador administrador, String sugerencias) {
        repositorio.buscarPorId(idHecho).ifPresent(hecho ->
                hecho.aceptarConSugerencias(administrador, sugerencias));
    }

    /**
     * Procesa la revisión de un hecho, rechazándolo.
     * @param idHecho ID del hecho a rechazar
     * @param administrador Administrador que realiza la revisión
     */
    public void rechazarHecho(String idHecho, Administrador administrador) {
        repositorio.buscarPorId(idHecho).ifPresent(hecho -> hecho.rechazar(administrador));
    }

    @Override
    public String toString() {
        return "Dinámica: " + nombreFuente;
    }
}
