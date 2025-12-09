package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.EnumEstadoSolicitud;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor @NoArgsConstructor
public class ModificacionSolicitudInputDTO {
    private String descripcion;
    private EnumEstadoSolicitud nuevoEstado;
}
