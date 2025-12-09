package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions;

public class NoHechosException extends RuntimeException {
    public NoHechosException() {
        super("No se encontraron hechos para actualizar");
    }
}
