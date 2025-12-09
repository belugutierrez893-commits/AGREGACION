package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.dtos.HechoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.dtos.PaginadaDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.List;

public interface IHechosService {
    public Flux<HechoDTO> obtenerTodosLosHechos(Pageable pageable) throws IOException;
    public HechoDTO obtenerPorId(Long id) throws IOException;
    public Boolean refrescarListaHechos() throws IOException;
    public Mono<Void> eliminarPorId(Long id);
}
