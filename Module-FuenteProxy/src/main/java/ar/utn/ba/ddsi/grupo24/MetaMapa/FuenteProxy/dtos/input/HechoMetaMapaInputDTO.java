package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.input;

import java.util.List;

public record HechoMetaMapaInputDTO(
        Long id,
        String titulo,
        String descripcion,
        String categoria,
        List<String> multimedias,
        Double longitud,
        Double latitud,
        String fechaCarga,
        Long idUsuario,
        String fechaAcontecimiento
) {}
