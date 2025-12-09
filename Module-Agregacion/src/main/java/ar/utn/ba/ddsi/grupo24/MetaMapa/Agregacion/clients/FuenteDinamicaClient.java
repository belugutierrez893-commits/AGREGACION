package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.clients;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.configs.FuenteProperties;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.clientes.HechoInputClienteDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.HechosMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes.SolicitudDeEliminacion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class FuenteDinamicaClient implements IFuenteClient {

    private final String baseUrl;
    private final String uriHechos;
    private final HechosMapper hechosMapper;

    private final WebClient webClient;
    private static final Logger logger = LoggerFactory.getLogger(FuenteDinamicaClient.class);

    public FuenteDinamicaClient(
            FuenteProperties fuenteProperties, HechosMapper hechosMapper
    ) {
        this.baseUrl = fuenteProperties.getDinamica().getBaseUrl();
        this.uriHechos = fuenteProperties.getDinamica().getUriHechos();
        this.webClient = WebClient.builder().baseUrl(this.baseUrl).build();
        this.hechosMapper = hechosMapper;
    }

    @Override
    public Flux<Hecho> traerHechosDeFuente() {
        return this.webClient.get()
                .uri(this.uriHechos)
                .retrieve()
                .bodyToFlux(HechoInputClienteDTO.class)
                .map(hechosMapper::toEntity)
                .map(hecho -> {
                    hecho.setFuente(Fuente.DINAMICA);
                    return hecho;
                });
    }

    @Override
    public Fuente getTipoFuente() {
        return Fuente.DINAMICA;
    }

    @Override
    public Mono<Void> enviarPeticionEliminacion(SolicitudDeEliminacion solicitud) {
        Long idReportado = solicitud.getHechoReportado().getIdExterno();
        return this.webClient.delete()
                .uri( uriBuilder -> uriBuilder
                        .path(this.uriHechos)
                        .queryParam("id", idReportado)
                        .build())
                .retrieve()
                .bodyToMono(Void.class);
    }

}
