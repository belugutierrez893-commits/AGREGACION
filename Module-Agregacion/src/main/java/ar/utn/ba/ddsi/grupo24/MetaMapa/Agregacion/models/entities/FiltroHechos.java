package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor @Getter
public class FiltroHechos {
    String categoria;
    LocalDateTime fecha_reporte_desde;
    LocalDateTime fecha_reporte_hasta;
    LocalDateTime fecha_acontecimiento_desde;
    LocalDateTime fecha_acontecimiento_hasta;
    Double latitud;
    Double longitud;
}
