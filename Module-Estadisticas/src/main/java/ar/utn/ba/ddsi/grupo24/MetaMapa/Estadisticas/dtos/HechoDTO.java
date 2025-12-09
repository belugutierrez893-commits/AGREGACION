package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos;

import lombok.*;

import java.util.List;

@Builder
public record HechoDTO(
        Long id,
        String fechaCarga,
        String titulo,
        String descripcion,
        String categoria,
        UbicacionDTO ubicacion,
        List<MultimediaDTO> multimedias,
        List<String> fuentes,
        String fechaAcontecimiento,
        String coleccion
) {}

