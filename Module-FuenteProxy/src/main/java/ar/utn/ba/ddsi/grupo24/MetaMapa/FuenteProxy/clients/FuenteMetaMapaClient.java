package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients;


import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.input.ColeccionInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.HechoProxyDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.SolicitudEliminacionOutputDTO;
import reactor.core.publisher.Flux;

public interface FuenteMetaMapaClient extends FuenteClient {
    public void solicitarEliminacion(SolicitudEliminacionOutputDTO solicitud);
    public Flux<HechoProxyDTO> getHechosByColeccion(Integer id);
    public Flux<ColeccionInputDTO> getColecciones();

    default public Boolean esInstanciaMetamapa() {
        return true;
    }
}
