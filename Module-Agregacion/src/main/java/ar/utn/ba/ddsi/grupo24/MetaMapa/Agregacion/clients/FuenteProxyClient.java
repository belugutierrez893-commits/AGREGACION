package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.clients;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.configs.FuenteProperties;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.HechosMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.clientes.proxy.HechoProxyInputClienteDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes.SolicitudDeEliminacion;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class FuenteProxyClient implements IFuenteClient {

    private final String baseUrl;
    private final String uriHechos;

    private final WebClient webClient;
    private final HechosMapper hechosMapper;

    public FuenteProxyClient(
            FuenteProperties fuenteProperties, HechosMapper hechoMapper
    ) {
        this.baseUrl = fuenteProperties.getProxy().getBaseUrl();
        this.uriHechos = fuenteProperties.getProxy().getUriHechos();
        this.hechosMapper = hechoMapper;
        this.webClient = WebClient.builder().baseUrl(this.baseUrl).build();
    }

    @Override
    public Flux<Hecho> traerHechosDeFuente() {
        return this.webClient.get()
                .uri(this.uriHechos)
                .retrieve()
                .bodyToFlux(HechoProxyInputClienteDTO.class)
                .map(hechosMapper::toEntity)
                .map(hecho -> {
                    hecho.setFuente(Fuente.PROXY);
                    return hecho;
                });
    }

    @Override
    public Mono<Void> enviarPeticionEliminacion(SolicitudDeEliminacion solicitud) {
        Long idReportado = solicitud.getHechoReportado().getIdExterno();
        return this.webClient.delete()
                .uri(uriBuilder -> uriBuilder
                        .path(this.uriHechos)
                        .queryParam("id", idReportado)
                        .build())
                .retrieve()
                .bodyToMono(Void.class);
    }

    @Override
    public Fuente getTipoFuente() {
        return Fuente.PROXY;
    }

}
