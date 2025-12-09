package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.clientes.proxy;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class HechoProxyInputClienteDTO {
    private Long id_api;
    private String origenApiNombre;
    private Fuente fuente;

    private String titulo;
    private String descripcion;
    private String categoria;
    private List<String> multimedias;

    private Double latitud;
    private Double longitud;

    private LocalDateTime fecha_hecho;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    private String origen;

    private String id_usuarioOrigen;
}
