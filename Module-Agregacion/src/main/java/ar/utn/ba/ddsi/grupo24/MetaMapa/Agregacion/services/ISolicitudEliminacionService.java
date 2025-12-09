package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.ModificacionSolicitudInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.SolicitudEliminacionInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.SolicitudDeEliminacionOutputDTO;

import java.util.List;

public interface ISolicitudEliminacionService {
    SolicitudDeEliminacionOutputDTO crearSolicitudDeEliminacion(SolicitudEliminacionInputDTO dto, Long usuarioResponsableId);
    SolicitudDeEliminacionOutputDTO modificarSolicitudEliminacion(long id, ModificacionSolicitudInputDTO dto, Long usuarioResponsableId);
    List<SolicitudDeEliminacionOutputDTO> obtenerTodasSolicitudesEliminacion();
}

