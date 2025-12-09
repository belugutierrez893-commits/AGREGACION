package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions;

public class SolicitudRechazadaPreviamenteException extends RuntimeException {
    public SolicitudRechazadaPreviamenteException() {
        super("Solicitud ya fue rechazada previamente");
    }
}
