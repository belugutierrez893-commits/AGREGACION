package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter @Getter @AllArgsConstructor
@Builder
public class LoginRequestDTO {
    private String email;
    private String password;
}
