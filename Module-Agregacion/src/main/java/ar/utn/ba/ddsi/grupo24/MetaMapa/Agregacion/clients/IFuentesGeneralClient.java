package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.clients;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import reactor.core.publisher.Flux;

public interface IFuentesGeneralClient {
    Flux<Hecho> _getHechosDeLasFuentes(Fuente... listaFuentes);
}
