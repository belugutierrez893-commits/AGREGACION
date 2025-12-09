package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.impl.FuenteDDSIClient.dtos;

public record HechoDDSIInputDTO(
    Long id,
    String titulo,
    String descripcion,
    String categoria,
    String path_multimedia,
    Double latitud,
    Double longitud,
    String fecha_hecho,
    String created_at,
    String updated_at
) {}

