package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.impl.FuenteDDSIClient;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.FuenteClient;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.impl.FuenteDDSIClient.dtos.HechoDDSIInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.impl.FuenteDDSIClient.dtos.PaginaDeHechosInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.HechoMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.impl.FuenteDDSIClient.dtos.login.LoginInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.HechoProxyDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.LoginRequestDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.OrigenAPI;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.FiltroHechosDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Objects;

/*
* API SWAGGER: https://api-ddsi.disilab.ar/public/api/documentation#/Desastres%20Naturales/2d25a8acace0bec3d1beabd3a6d9e607
*
* !!!!! ACÁ SE REALIZA EL MAPPEO DE LOS DATOS DE LA FUENTE EXTERNA (DDSI) A NUESTRO DTO INTERNO (HechoOutputDTO)
*
* PARA CADA FUENTE EXTERNA HAY UN DTO DE ENTRADA (INPUT DTO) ESPECÍFICO, QUE REFLEJA LA ESTRUCTURA DE LOS DATOS QUE NOS VA A LLEGAR
* Y CON EL MAPPER ADAPTAMOS ESE DTO DE ENTRADA A NUESTRO DTO INTERNO (OUTPUT DTO)
*
* */
@Component
public class FuenteDDSIClient implements FuenteClient { // adapter concreto implementa interfaz adapter

    private static final Logger logger = LoggerFactory.getLogger(FuenteDDSIClient.class);
    private final WebClient client;
    private final LoginRequestDTO credentials;

    public FuenteDDSIClient(
            @Value("${url-api-ddsi}") String url,
            @Value("${email}") String email,
            @Value("${password}") String password)
    {
        this.credentials = LoginRequestDTO.builder()
                .email(email)
                .password(password)
                .build();
        this.client = WebClient.builder()
                .baseUrl(url)
                .build();
    }

    public OrigenAPI getEnum() {
        return OrigenAPI.DDSI;
    }


    @Override
    public Flux<HechoProxyDTO> getHechos(FiltroHechosDTO filtro) {
        return client
                .get()
                .uri(uriBuilder ->
                        uriBuilder
                                .pathSegment("desastres")
                                .queryParam("page", 0)
                                .queryParam("per_page", 100000) // queremos traernos todos los hechos de una. TODO: manejar paginación correctamente. Objetivo: Traernos todas las páginas
                                .build())
                .header("Authorization", "Bearer " + this.getAccessToken())
                .retrieve()
                .bodyToMono(PaginaDeHechosInputDTO.class)
                .map(PaginaDeHechosInputDTO::data)
                .flatMapMany(Flux::fromIterable)

                // FILTROS
                .filter(dto -> filtro.categoria() == null || filtro.categoria().equals(dto.categoria()))
                .filter(dto -> filtro.latitud() == null || filtro.latitud().equals(dto.latitud()))
                .filter(dto -> filtro.longitud() == null || filtro.longitud().equals(dto.longitud()))
                .filter(dto -> filtro.fecha_acontecimiento_desde() == null || filtro.fecha_acontecimiento_desde()
                        .isBefore(LocalDateTime.parse(dto.fecha_hecho())))
                .filter(dto -> filtro.fecha_acontecimiento_hasta() == null || filtro.fecha_acontecimiento_hasta()
                        .isAfter(LocalDateTime.parse(dto.fecha_hecho())))
                .filter(dto -> filtro.fecha_reporte_desde() == null || filtro.fecha_reporte_desde()
                        .isBefore(LocalDateTime.parse(dto.created_at())))
                .filter(dto -> filtro.fecha_reporte_hasta() == null || filtro.fecha_reporte_hasta()
                        .isAfter(LocalDateTime.parse(dto.created_at())))
                // FIN FILTROS

                .map(HechoMapper::toHechoProxyDTO)
                .onErrorResume(e -> {
                    logger.error("Error al obtener hechos de la fuente DDSi: {}", e.getMessage());
                    return Flux.empty();
                });
    }

    @Override
    public Mono<HechoProxyDTO> getHechoById(Integer id_api) {
        return client
                .get()
                .uri(uriBuilder -> uriBuilder
                        .pathSegment("desastres", id_api.toString())
                        .build()
                )
                .header("Authorization", "Bearer " + this.getAccessToken())
                .retrieve()
                .bodyToMono(HechoDDSIInputDTO.class)
                .map(HechoMapper::toHechoProxyDTO)
                .onErrorResume(e -> {
                    logger.error("Error al obtener hecho de la fuente DDSi: {}", e.getMessage());
                    return Mono.empty();
                });
    }

    private String getAccessToken() {
        LoginInputDTO login = this.client.post()
                .uri("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(credentials)
                .retrieve()
                .bodyToMono(LoginInputDTO.class)
                .block();

        if(login == null || login.error()) {
            throw new RuntimeException("Error al obtener token: Credenciales inválidas");
        }

        var token = login.data().access_token();
        logger.debug("loginInputDTO ");
        logger.debug("Token: {}", token);

        assert token != null;
        return token;
    }
}
