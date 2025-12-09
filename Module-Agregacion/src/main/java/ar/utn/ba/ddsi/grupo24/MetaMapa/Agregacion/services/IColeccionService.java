package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.CriteriosDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.HechoOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.ColeccionInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.ColeccionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.PaginadaOutputDTO;

import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IColeccionService {
    ColeccionOutputDTO crearColeccion(ColeccionInputDTO coleccion);

    ColeccionOutputDTO obtenerColeccion(String handle, Integer limiteHechosMuestra);

    Mono<Void> eliminarColeccion(String handle);

    ColeccionOutputDTO modificarColeccion(ColeccionInputDTO coleccion, String handle);

    PaginadaOutputDTO<ColeccionOutputDTO> obtenerColecciones(Pageable paginable, Integer limiteHechosMuestra);

    public Flux<HechoOutputDTO> obtenerHechosEnColeccion(String handle, Pageable pageable, CriteriosDTO criterios, Boolean navegacion_curada);

    Mono<Integer> actualizarColecciones();

    //    List<HechoOutputDTO> filtrar(String handle, List<CriteriosDTO> filtros);
}
