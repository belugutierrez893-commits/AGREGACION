package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.EnumEstadoSolicitud;
import lombok.*;

@Builder
@AllArgsConstructor
@Getter
public class SolicitudDeEliminacionOutputDTO {
    private Long id;
    private Long id_hecho_reportado;
    private EnumEstadoSolicitud estado;
    private String mensaje_justificativo;
    private String fecha_creacion;
}
