package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.EnumEstadoSolicitud;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SolicitudEliminacionInputDTO {
    private String descripcion;
    private Long idHechoReportado;
    private EnumEstadoSolicitud estado;
    private Long idUsuario;
}
