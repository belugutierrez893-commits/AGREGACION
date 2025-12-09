package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos;

import lombok.Builder;
import lombok.Data;
import java.util.Map;

@Data
@Builder
public class EstadisticaOutputDTO {
    private Map<String, String> provinciaMasReportesPorColeccion;
    private String categoriaMasFrecuente;
    private Map<String, String> provinciaMasReportesPorCategoria;
    private Map<String, Integer> horaMasFrecuentePorCategoria;
    private long cantidadSolicitudesSpam;
}

