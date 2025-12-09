package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.input;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.CriterioDePertenencia;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.FuenteClient;

public record ColeccionInputDTO(
        String titulo,
        String descripcion,
        FuenteClient fuente,
        CriterioDePertenencia criterio
) {
}