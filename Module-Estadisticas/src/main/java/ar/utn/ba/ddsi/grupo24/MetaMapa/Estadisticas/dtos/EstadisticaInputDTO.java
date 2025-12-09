package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class EstadisticaInputDTO {
    private List<HechoDTO> hechos;
    private List<SolicitudEliminacionDTO> solicitudes;
    private Map<String, List<HechoDTO>> coleccionHechos;
}

