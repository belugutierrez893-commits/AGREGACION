package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos;

public record UbicacionDTO(
        String provincia,
        String localidad,
        Double longitud,
        Double latitud
) {
}
