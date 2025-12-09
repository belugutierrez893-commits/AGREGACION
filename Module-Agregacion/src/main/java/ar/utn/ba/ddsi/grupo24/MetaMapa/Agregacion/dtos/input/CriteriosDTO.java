package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class CriteriosDTO {
    private String titulo;
    private String categoria;
    private String descripcion;
    private LocalDateTime fechaCargaDesde;
    private LocalDateTime fechaCargaHasta;
    private LocalDateTime fechaSucesoDesde;
    private LocalDateTime fechaSucesoHasta;
    private String dataset;
    private String usuarioId;
    private Boolean esMultimedia;
}
//aclaracion los datos matchean automaticamente y solo hace uso de las atributos de la
//clase especifica
//por ejemplo criterioDePertencia -> Titulo
//est