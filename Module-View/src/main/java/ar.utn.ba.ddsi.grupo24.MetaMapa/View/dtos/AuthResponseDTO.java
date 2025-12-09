package ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @Builder
@NoArgsConstructor @AllArgsConstructor
public class AuthResponseDTO {
    private String accessToken;
    private String refreshToken;
}