package ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Builder
public record HechoDTO(
     Long id,
     String titulo,
     String descripcion,
     String categoria,
     UbicacionDTO ubicacion,
     List<String> paths_multimedia,
     Fuente fuente,
     Boolean estaConsensuado,
     LocalDateTime fecha_acontecimiento,
     LocalDateTime fecha_carga,
     LocalDateTime fecha_modificacion
) {}
