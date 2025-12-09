package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.OrigenAPI;
import lombok.*;

/*
 * Se usa para mandar requests hacia una fuente MetaMapa.
 * */
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Builder
public class SolicitudEliminacionOutputDTO {
        String mensajeJustificativo;
        Long id_hecho_metamapa; // sabemos que el OrigenAPI es METAMAPA
        OrigenAPI api_instancia_metamapa;
}