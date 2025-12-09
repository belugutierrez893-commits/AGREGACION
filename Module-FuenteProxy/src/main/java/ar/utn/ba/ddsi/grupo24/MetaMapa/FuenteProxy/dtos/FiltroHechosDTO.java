package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos;

import java.time.LocalDateTime;

public record FiltroHechosDTO(
        String categoria,
        LocalDateTime fecha_reporte_desde,
        LocalDateTime fecha_reporte_hasta,
        LocalDateTime fecha_acontecimiento_desde,
        LocalDateTime fecha_acontecimiento_hasta,
        Double latitud,
        Double longitud
) {
}