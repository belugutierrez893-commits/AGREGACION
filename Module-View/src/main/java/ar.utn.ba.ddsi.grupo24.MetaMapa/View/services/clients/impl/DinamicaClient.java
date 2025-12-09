package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.HechoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.IDinamicaClient;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.internal.WebAPICallerClient;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.client.WebClient;


@Component
@Primary
@RequiredArgsConstructor
public class DinamicaClient implements IDinamicaClient {
    private final WebAPICallerClient webAPICallerClient;
    private final WebClient webClient = WebClient.builder().build();
    @Value("${dinamica.url}")
    private String dinamicaUrl;

    @Override
    public void enviarNuevoHecho(MultiValueMap<String, HttpEntity<?>> body) {
        this.webAPICallerClient.postMultipartFormData(dinamicaUrl + "/hechos", body, Void.class);
    }

    @Override
    public void actualizarHecho(HechoDTO hechoDTO, Long id) {
        this.webAPICallerClient.put(dinamicaUrl + "/hechos/" + id, hechoDTO, Void.class);
    }


}
