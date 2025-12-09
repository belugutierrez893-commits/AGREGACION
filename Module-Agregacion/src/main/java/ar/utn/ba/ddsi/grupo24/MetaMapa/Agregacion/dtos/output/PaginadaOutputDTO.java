package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.data.domain.Page;

import java.util.List;


public record PaginadaOutputDTO<T>(
        Integer current_page, // es de 0-based index
        List<T> data,
        Boolean hasPrev,
        Boolean hasNext,
        Integer total_pages,
        Integer page_size,
        Long total_items
) {
    public static <T> PaginadaOutputDTO<T> fromPage(Page<T> page) {
        return new PaginadaOutputDTO<>(
                page.getNumber(),
                page.getContent(),
                page.hasPrevious(),
                page.hasNext(),
                page.getTotalPages(),
                page.getSize(),
                page.getTotalElements()
        );
    }
}
