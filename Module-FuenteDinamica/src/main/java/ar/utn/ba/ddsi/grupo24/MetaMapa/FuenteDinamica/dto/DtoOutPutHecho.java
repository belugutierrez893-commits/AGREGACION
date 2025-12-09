package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@Builder
public class DtoOutPutHecho {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private List<String> multimedias;
    private Double longitud;
    private Double latitud;

    private LocalDateTime fecha_hecho;
    private LocalDateTime created_at;//fechaCreacion
    private LocalDateTime updated_at;//fechaUltimaModificacion
    private String  fuente = "DINAMICA";
    private String id_usuarioOrigen;
}
