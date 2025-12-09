package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.SolicitudDeEliminacionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes.SolicitudDeEliminacion;
import lombok.experimental.UtilityClass;

@UtilityClass
public class SolicitudesDeEliminacionMapper {
    public static SolicitudDeEliminacionOutputDTO toDTO(SolicitudDeEliminacion soli) {
        return SolicitudDeEliminacionOutputDTO.builder()
                .id(soli.getId())
                .id_hecho_reportado(soli.getHechoReportado().getId())
                .estado(soli.getEstado())
                .mensaje_justificativo(soli.getMensajeJustificativo())
                .fecha_creacion(soli.getFechaCreacion().toString())
                .build();
    }
}
