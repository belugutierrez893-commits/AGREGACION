/*
package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.*;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.exceptions.NotFoundException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.IAgregacionClient;
import jdk.jshell.spi.ExecutionControl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;

import java.util.List;

@Component
//@Profile("fake")
public class AgregacionClientMock implements IAgregacionClient {

    private final WebClient webClient = WebClient.builder().build();
    @Value("${agregacion.url}")
    private String agregacionUrl;

    private final List<HechoDTO> hechos = List.of(
            HechoDTO.builder()
                    .id(1L)
                    .titulo("Hecho 1")
                    .descripcion("Descripcion del hecho 1")
                    .categoria("Categoria 1")
                    .fecha_carga("2023-10-01T10:00:00Z")
                    .fecha_acontecimiento("2023-09-30T15:00:00Z")
                    .ubicacion(new UbicacionDTO(-58.3772300, -34.6131500))
                    .paths_multimedia(List.of())
                    .fuente(List.of("Fuente 1", "Fuente 2"))
                    .build(),
            HechoDTO.builder()
                    .id(2L)
                    .titulo("Hecho 2")
                    .descripcion("Descripcion del hecho 2")
                    .categoria("Categoria 2")
                    .fecha_carga("2023-10-02T11:00:00Z")
                    .fecha_acontecimiento("2023-10-01T16:00:00Z")
                    .ubicacion(new UbicacionDTO(-67.4567800, -32.5789100))
                    .paths_multimedia(List.of())
                    .fuente(List.of("Fuente 3"))
                    .build(),
            HechoDTO.builder()
                    .id(3L)
                    .titulo("Hecho 3")
                    .descripcion("Descripcion del hecho 3")
                    .categoria("Categoria 3")
                    .fecha_carga("2023-10-03T12:00:00Z")
                    .fecha_acontecimiento("2023-10-02T17:00:00Z")
                    .ubicacion(new UbicacionDTO(-57.3890100, -33.6234500))
                    .paths_multimedia(null)
                    .fuente(List.of("Fuente 4", "Fuente 5"))
                    .build(),
            HechoDTO.builder()
                    .id(4L)
                    .titulo("Hecho 4")
                    .descripcion("Descripcion del hecho 4")
                    .categoria("Categoria 4")
                    .fecha_carga("2023-10-04T13:00:00Z")
                    .fecha_acontecimiento("2023-10-03T18:00:00Z")
                    .ubicacion(new UbicacionDTO(-58.4123400, -34.5890200))
                    .paths_multimedia(List.of())
                    .fuente(List.of("Fuente 6"))
                    .build(),
            HechoDTO.builder()
                    .id(5L)
                    .titulo("Hecho 5")
                    .descripcion("Descripcion del hecho 5")
                    .categoria("Categoria 5")
                    .fecha_carga("2023-10-05T14:00:00Z")
                    .fecha_acontecimiento("2023-10-04T19:00:00Z")
                    .ubicacion(new UbicacionDTO(-58.3678900, -34.6012300))
                    .paths_multimedia(null)
                    .fuente(List.of("Fuente 7", "Fuente 8"))
                    .build(),
            HechoDTO.builder()
                    .id(6L)
                    .titulo("Hecho 6")
                    .descripcion("Descripcion del hecho 6")
                    .categoria("Categoria 1")
                    .fecha_carga("2023-10-06T15:00:00Z")
                    .fecha_acontecimiento("2023-10-05T20:00:00Z")
                    .ubicacion(new UbicacionDTO(-58.4567800, -34.5789100))
                    .paths_multimedia(List.of())
                    .fuente(List.of("Fuente 9"))
                    .build(),
            HechoDTO.builder()
                    .id(7L)
                    .titulo("Hecho 7")
                    .descripcion("Descripcion del hecho 7")
                    .categoria("Categoria 2")
                    .fecha_carga("2023-10-07T16:00:00Z")
                    .fecha_acontecimiento("2023-10-06T21:00:00Z")
                    .ubicacion(new UbicacionDTO(-58.3890100, -34.6234500))
                    .paths_multimedia(List.of())
                    .fuente(List.of("Fuente 10", "Fuente 11"))
                    .build(),
            HechoDTO.builder()
                    .id(8L)
                    .titulo("Hecho 8")
                    .descripcion("Descripcion del hecho 8")
                    .categoria("Categoria 3")
                    .fecha_carga("2023-10-08T17:00:00Z")
                    .fecha_acontecimiento("2023-10-07T22:00:00Z")
                    .ubicacion(new UbicacionDTO(-58.4123400, -34.5890200))
                    .paths_multimedia(null)
                    .fuente(List.of("Fuente 12"))
                    .build(),
            HechoDTO.builder()
                    .id(9L)
                    .titulo("Hecho 9")
                    .descripcion("Descripcion del hecho 9")
                    .categoria("Categoria 4")
                    .fecha_carga("2023-10-09T18:00:00Z")
                    .fecha_acontecimiento("2023-10-08T23:00:00Z")
                    .ubicacion(new UbicacionDTO(-58.3678900, -34.6012300))
                    .paths_multimedia(null)
                    .fuente(List.of("Fuente 13", "Fuente 14"))
                    .build(),
            HechoDTO.builder()
                    .id(10L)
                    .titulo("Hecho 10")
                    .descripcion("Descripcion del hecho 10")
                    .categoria("Categoria 5")
                    .fecha_carga("2023-10-10T19:00:00Z")
                    .fecha_acontecimiento("2023-10-09T00:00:00Z")
                    .ubicacion(new UbicacionDTO(-58.4567800, -34.5789100))
                    .paths_multimedia(List.of())
                    .fuente(List.of("Fuente 15"))
                    .build()
    );

    @Override
    public HechoDTO obtenerHechoById(Long id) throws NotFoundException {
        return hechos.stream()
                .filter(h -> h.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Hecho no encontrado con id: " + id));
    }

    @Override
    public HechosPaginadaDTO obtenerHechos(Integer page, Integer per_page, String sort) {
        return HechosPaginadaDTO.builder()
                .current_page(Math.toIntExact(page))
                .data(hechos.subList(Math.toIntExact(page), Math.toIntExact(per_page)))
                .hasPrev(page > 0)
                .hasNext(page + per_page < hechos.size() - 1)
                .page_size(Math.toIntExact(per_page))
                .total_pages((int) Math.ceil((double) hechos.size() / per_page))
                .total_items((long) hechos.size())
                .build();
    }

    @Override
    public ColeccionDTO buscarColeccionByHandle(String handle) throws NotFoundException {
        return null;
    }

    @Override
    public ColeccionPaginadoDTO buscarColeccionPaginado(Integer page, Integer per_page,
                                                        Integer hechos_limit, String sort) {
        try {
            return this.webClient
                    .get()
                    .uri(agregacionUrl + "/colecciones?" +
                            "page=" + page + "&size=" + per_page +
                            "&limiteHechos=" + hechos_limit)
                    .retrieve()
                    .bodyToMono(ColeccionPaginadoDTO.class)
                    .block();

        } catch (WebClientRequestException e) {
            throw new RuntimeException("Error al intentar enviar una request.", e);
        }
    }
}
*/
