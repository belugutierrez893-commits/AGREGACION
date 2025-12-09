package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.dtos;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.OrigenHecho;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;


@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HechoDTO { // los DTOs no siempre deben ser populados en su totalidad
    private Long id;
    private String fuente;
    private String titulo;
    private String descripcion;
    private String categoria; //Categoria
    private List<String> multimedias; // Si es null, entonces el Hecho es de tipo texto, sino es de tipo multimedia.

    private Double latitud;
    private Double longitud;

    private LocalDateTime fecha_hecho;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

//    private String origen;
}
