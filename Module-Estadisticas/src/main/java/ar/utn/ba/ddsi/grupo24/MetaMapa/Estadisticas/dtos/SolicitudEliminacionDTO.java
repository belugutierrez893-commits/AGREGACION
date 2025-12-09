package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudEliminacionDTO {
    private String descripcion;
    private Long idHechoReportado;
    private EstadoSolicitud nuevoEstado;
    private Long idUsuario;
    private String hechoTitulo;
    private Boolean esSpam;
}
