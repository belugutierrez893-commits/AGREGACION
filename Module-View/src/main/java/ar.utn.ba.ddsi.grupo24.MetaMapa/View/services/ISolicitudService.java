package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.SolicitudDTO;

import java.util.List;

public interface ISolicitudService {
    public List<SolicitudDTO> obtenerSolicitudes();
    // TODO hacer más metodos para obtener en casos particulares, más adelante.
}
