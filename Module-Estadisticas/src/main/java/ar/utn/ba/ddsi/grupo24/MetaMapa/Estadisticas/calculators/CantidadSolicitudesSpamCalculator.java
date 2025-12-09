package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.calculators;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos.SolicitudEliminacionDTO;
import java.util.List;

public class CantidadSolicitudesSpamCalculator {

    public long calcular(List<SolicitudEliminacionDTO> solicitudes) {
        return solicitudes.stream()
                .filter(SolicitudEliminacionDTO::getEsSpam)
                .count();
    }
}
