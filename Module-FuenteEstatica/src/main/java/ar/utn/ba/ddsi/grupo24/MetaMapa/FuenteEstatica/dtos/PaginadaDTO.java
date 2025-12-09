package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.dtos;

import lombok.Builder;

import java.util.List;

@Builder
public record PaginadaDTO<T>(
        Integer current_page, // El psicópata de Pageable tiene 0-based index :(
        List<T> data,
        Boolean hasPrev,
        Boolean hasNext,
        Integer total_pages,
        Integer page_size,
        Long total_items
) {
}
