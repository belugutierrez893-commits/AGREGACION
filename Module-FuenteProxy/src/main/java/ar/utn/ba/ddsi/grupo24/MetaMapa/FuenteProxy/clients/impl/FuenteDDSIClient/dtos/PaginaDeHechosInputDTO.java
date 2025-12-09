package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.impl.FuenteDDSIClient.dtos;

import java.util.List;

public record PaginaDeHechosInputDTO(
        Integer current_page,
        List<HechoDDSIInputDTO> data,
        String first_page_url,
        Integer from,
        Integer last_page,
        String last_page_url,
        String next_page_url,
        String path,
        Integer per_page,
        String prev_page_url,
        Integer to,
        Integer total
) {
}