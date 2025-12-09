package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.CriterioDePertenencia;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.FuenteClient;

public record ColeccionOutputDTO(
        Integer id,
        String titulo,
        String descripcion,
        FuenteClient fuente,
        CriterioDePertenencia criterio
) {
}