package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.OrigenAPI;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Getter
public class HechoProxyDTO {
//    private Long id; // el id interno que usa proxy
    private Long id_api; // el id que nos da la API externa
    private OrigenAPI origenApiNombre; // la API externa de la que proviene el hecho

    @Builder.Default
    private String fuente = "PROXY"; // hardcodeado mmmm

    private String titulo;
    private String descripcion;
    private String categoria;
    private List<String> multimedias;

    private Double longitud;
    private Double latitud;

    private Long id_UsuarioOrigen;

    private LocalDateTime fecha_hecho;
//    private LocalDateTime fechaCarga;
    private LocalDateTime updated_at;
    private LocalDateTime created_at;


}