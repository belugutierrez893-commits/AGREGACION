package ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos;


import java.util.List;

public record ColeccionPaginadoDTO(
        Integer current_page, // El psicópata de Pageable tiene 0-based index :(
        List<ColeccionDTO> data,
        Boolean hasPrev,
        Boolean hasNext,
        Integer total_pages,
        Integer page_size,
        Long total_items
) {
    public ColeccionPaginadoDTO withData(List<ColeccionDTO> data) {
        return new ColeccionPaginadoDTO(current_page, data, hasPrev, hasNext, total_pages, page_size, total_items);
    }
}