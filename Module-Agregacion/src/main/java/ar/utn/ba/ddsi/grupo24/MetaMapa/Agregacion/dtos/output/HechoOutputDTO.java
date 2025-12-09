package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.clientes.proxy.UbicacionDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HechoOutputDTO {

    private Long id;

    private String titulo;
    private String descripcion;
    private String categoria;

    private List<String> paths_multimedia;
    private UbicacionDTO ubicacion;

    private LocalDateTime fecha_acontecimiento;
    private LocalDateTime fecha_carga;
    private LocalDateTime fecha_modificacion;
    private Boolean estaConsensuado;

    private String id_usuario_origen;
    private String origen;
    private String origen_api_nombre;

    private Fuente fuente;

}
