package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.clientes.proxy;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class UbicacionDTO {
    private Double longitud;
    private Double latitud;
}
