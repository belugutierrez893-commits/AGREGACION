package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions;

public class NoColeccionesException extends RuntimeException {
    public NoColeccionesException() {
        super("No se encontraron colecciones para actualizar");
    }
}
