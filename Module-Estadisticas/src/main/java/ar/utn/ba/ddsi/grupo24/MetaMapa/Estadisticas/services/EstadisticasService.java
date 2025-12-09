package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.calculators.*;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EstadisticasService implements IEstadisticasService {


    //Variable para cada instancia de las diferentes estadisticas.
    private final CategoriaMasFrecuenteCalculator categoriaCalc = new CategoriaMasFrecuenteCalculator();
    private final HoraMasFrecuentePorCategoriaCalculator horaCalc = new HoraMasFrecuentePorCategoriaCalculator();
    private final CantidadSolicitudesSpamCalculator spamCalc = new CantidadSolicitudesSpamCalculator();
    private final ProvinciaMasReportesPorColeccionCalculator provinciaColeccionCalc = new ProvinciaMasReportesPorColeccionCalculator();
    private final ProvinciaMasReportesPorCategoriaCalculator provinciaCategoriaCalc = new ProvinciaMasReportesPorCategoriaCalculator();

    @Override
    public void actualizarEstadisticas() {
        System.out.println("Actualizando estadisticas...");

    }

    @Override
    public EstadisticaOutputDTO calcularEstadisticas(EstadisticaInputDTO input) {
        List<HechoDTO> hechos = input.getHechos();
        List<SolicitudEliminacionDTO> solicitudes = input.getSolicitudes();


        //  Cada Estadistica on una variable.
        String categoriaMasFrecuente = categoriaCalc.calcular(hechos);
        Map<String, Integer> horaMasFrecuentePorCategoria = horaCalc.calcular(hechos);
        long cantidadSolicitudesSpam = spamCalc.calcular(solicitudes);
        Map<String, String> provinciaMasReportesPorCategoria = provinciaCategoriaCalc.calcular(hechos);
        Map<String, String> provinciaMasReportesPorColeccion = provinciaColeccionCalc.calcular(hechos);


        return EstadisticaOutputDTO.builder()
                .provinciaMasReportesPorColeccion(provinciaMasReportesPorColeccion)
                .categoriaMasFrecuente(categoriaMasFrecuente)
                .provinciaMasReportesPorCategoria(provinciaMasReportesPorCategoria)
                .horaMasFrecuentePorCategoria(horaMasFrecuentePorCategoria)
                .cantidadSolicitudesSpam(cantidadSolicitudesSpam)
                .build();
    }
}
