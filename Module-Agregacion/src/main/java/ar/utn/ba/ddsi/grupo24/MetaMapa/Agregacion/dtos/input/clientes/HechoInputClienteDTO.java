package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.clientes;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HechoInputClienteDTO { // CAMBIAR DE NOMBRE A MAS DESCRIPTIVO
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private List<String> multimedias;

    private Double latitud;
    private Double longitud;

    private LocalDateTime fecha_hecho;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    //ORIGENES: PROXY | ESTATICA | DINAMICA
    // El unico nulleable es id_usuarioOrigen
    // dado que pueden subir hechos personas no registradas
    private String origenApiNombre;
    private String origen;//indica el nombre del archivo csv de estatica
    private String id_usuarioOrigen;

    private Fuente fuente;
}
