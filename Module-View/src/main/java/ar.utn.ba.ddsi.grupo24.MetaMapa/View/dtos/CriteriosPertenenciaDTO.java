package ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CriteriosPertenenciaDTO {
    private String titulo;
    private String categoria;
    private String descripcion;
    private LocalDateTime fechaCargaDesde;
    private LocalDateTime fechaCargaHasta;
    private LocalDateTime fechaSucesoDesde;
    private LocalDateTime fechaSucesoHasta;
    private String dataset;
    private String usuarioId;
    private Integer idUbicacionPais;
    private Integer idUbicacionProvincia;
    private Integer idUbicacionLocalidad;
}
