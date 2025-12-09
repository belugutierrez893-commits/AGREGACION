package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.impl.FuenteDDSIClient.dtos.login;


public record LoginData(
        String access_token,
        String token_type,
        User user
) {}
