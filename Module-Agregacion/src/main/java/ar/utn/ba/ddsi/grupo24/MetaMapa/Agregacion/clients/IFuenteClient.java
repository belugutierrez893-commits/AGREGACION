package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.clients;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes.SolicitudDeEliminacion;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IFuenteClient {
    Flux<Hecho> traerHechosDeFuente();
    Fuente getTipoFuente();
    Mono<Void> enviarPeticionEliminacion(SolicitudDeEliminacion solicitud);
}
