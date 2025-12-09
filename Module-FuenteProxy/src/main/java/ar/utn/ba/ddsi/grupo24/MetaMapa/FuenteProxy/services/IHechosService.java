package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.FiltroHechosDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.HechoProxyDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.OrigenAPI;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IHechosService {
    public Flux<HechoProxyDTO> getHechos(Pageable pageable, FiltroHechosDTO filtro);
//    public Mono<HechoProxyDTO> getHechoBy(Integer id_api, OrigenAPI enumAPI);
    public Mono<Void> eliminarHecho(Integer id_api, OrigenAPI origenAPI, String justificacion);
}
