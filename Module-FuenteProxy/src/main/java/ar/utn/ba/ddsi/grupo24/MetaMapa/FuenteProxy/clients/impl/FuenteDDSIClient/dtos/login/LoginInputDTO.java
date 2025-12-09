package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.impl.FuenteDDSIClient.dtos.login;

public record LoginInputDTO(
        Boolean error,
        String message,
        LoginData data
) {
}