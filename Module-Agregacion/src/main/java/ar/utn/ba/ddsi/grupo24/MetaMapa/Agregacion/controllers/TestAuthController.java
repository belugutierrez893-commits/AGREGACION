package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.cronjobs.AlgoritmoConsensoScheduler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/test/auth")
public class TestAuthController {

    WebClient webClient = WebClient.builder().build();
    @Autowired
    AlgoritmoConsensoScheduler algoritmoConsensoScheduler;

    @PreAuthorize("hasAuthority('read:saludo')")
    @GetMapping
    public String test(@RequestHeader("Authorization") String authHeader) {
        try {
            return webClient.get()
                    .uri("http://localhost:8083/api/test")
                    .header("Authorization", authHeader)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
        } catch (WebClientResponseException.Unauthorized e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token inválido o expirado");
        }
    }

    @GetMapping("/consenso")
    public String consensuar() {
        algoritmoConsensoScheduler.actualizarConsensoDeHechos();
        return "ok";
    }
}
