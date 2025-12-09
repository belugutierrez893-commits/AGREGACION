package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.HechoProxyDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.OrigenAPI;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.FiltroHechosDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public interface FuenteClient { // interfaz adapter
    /*
    * Es mejor pedir que filtren durante la GET Request a las APIs externas,
    * de esta forma, ahorramos ancho de banda y
    * también le ahorramos trabajo de procesamiento a nuestro sistema, que tendrá que volver a aplicar el filtro.
    * Es mejor filtrar 50 que 100.
    *
    * Aquellas APIs que no poseen paginación, deberán ser manejadas en su respectivo Client para simular una paginación.
    * */
    public Flux<HechoProxyDTO> getHechos(FiltroHechosDTO filtro); // el filtro puede ser null
    public Mono<HechoProxyDTO> getHechoById(Integer id_api);

    public OrigenAPI getEnum(); // importante implementar para poder reconocerlos en el Service

    default public Boolean esInstanciaMetamapa() {
        return false;
    }
}

