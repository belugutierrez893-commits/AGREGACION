package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.internal.WebAPICallerClient;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TestService {
    @Autowired
    WebAPICallerClient webClient;

    @Value("${dinamica.url}")
    private String baseUrl;

    public String getSaludo() {

        return webClient.get(baseUrl + "/test-auth", String.class);
    }
}
