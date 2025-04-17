package domain.solicitudes;

import domain.Administrador;
import domain.Contribuyente;
import domain.Hecho;
import java.time.LocalDateTime;

public class SolicitudEliminacion {
    private Contribuyente solicitante;
    private Hecho hechoAEliminar;
    private String motivoSolicitud;
    private EstadoSolicitud estadoSolicitud;
    private Administrador quienRevisoFue;
    private LocalDateTime fechaSolicitud;
    private LocalDateTime fechaRevision;

    private void actualizarHecho() {

    }
}
