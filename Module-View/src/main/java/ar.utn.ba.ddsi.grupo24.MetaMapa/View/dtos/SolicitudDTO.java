package ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudDTO {
    private String descripcion;
    private Long idHechoReportado;
    private EstadoSolicitud nuevoEstado;
    private Long idUsuario;
    private String hechoTitulo;
}
