package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.clients;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.configs.FuenteProperties;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.clientes.HechoInputClienteDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.HechosMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes.SolicitudDeEliminacion;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class FuenteEstaticaClient implements IFuenteClient {

    private final String baseUrl;
    private final String uriHechos;
    private final HechosMapper hechosMapper;

    private final WebClient webClient;

    public FuenteEstaticaClient(
            FuenteProperties fuenteProperties, HechosMapper hechosMapper
    ) {
        this.baseUrl = fuenteProperties.getEstatica().getBaseUrl();
        this.uriHechos = fuenteProperties.getEstatica().getUriHechos();
        this.hechosMapper = hechosMapper;
        this.webClient = WebClient.builder().baseUrl(this.baseUrl).build();
    }

    @Override
    public Flux<Hecho> traerHechosDeFuente() {
        return this.webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(this.uriHechos)
//                        .queryParam("page", 1)
//                        .queryParam("per_page", 20)
                        .build()
                )
                .retrieve()
                .bodyToFlux(HechoInputClienteDTO.class)
                .map(hechosMapper::toEntity)
                .map(hecho -> {
                    hecho.setFuente(Fuente.ESTATICA);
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
        return Fuente.ESTATICA;
    }


}