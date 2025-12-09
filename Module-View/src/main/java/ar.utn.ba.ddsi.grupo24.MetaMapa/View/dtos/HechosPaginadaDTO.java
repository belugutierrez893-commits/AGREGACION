package ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos;

import lombok.Builder;

import java.util.List;

@Builder
public record HechosPaginadaDTO(
        Integer current_page, // El psicópata de Pageable tiene 0-based index :(
        List<HechoDTO> data,
        Boolean hasPrev,
        Boolean hasNext,
        Integer total_pages,
        Integer page_size,
        Long total_items
) {
}
