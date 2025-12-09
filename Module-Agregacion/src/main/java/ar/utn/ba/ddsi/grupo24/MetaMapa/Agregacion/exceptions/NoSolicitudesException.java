package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions;

public class NoSolicitudesException extends RuntimeException {
    public NoSolicitudesException() {
        super("Solicitud no encontrada");
    }
}
